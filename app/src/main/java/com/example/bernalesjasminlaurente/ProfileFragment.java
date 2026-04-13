package com.example.bernalesjasminlaurente;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView tvMyListings = view.findViewById(R.id.tv_my_listings);
        TextView tvTradeHistory = view.findViewById(R.id.tv_trade_history);
        TextView tvSettings = view.findViewById(R.id.tv_settings);
        TextView tvLogOut = view.findViewById(R.id.tv_log_out);

        tvMyListings.setOnClickListener(v -> replaceFragment(new MyListingsFragment(), "My Listings"));
        tvTradeHistory.setOnClickListener(v -> replaceFragment(new TradeHistoryFragment(), "Trade History"));
        tvSettings.setOnClickListener(v -> replaceFragment(new SettingsFragment(), "Settings"));

        tvLogOut.setOnClickListener(v -> showLogoutConfirmation());

        return view;
    }

    private void replaceFragment(Fragment fragment, String title) {
        if (getActivity() != null) {
            // Update toolbar title if needed
            TextView toolbarTitle = getActivity().findViewById(R.id.toolbar_title);
            if (toolbarTitle != null) {
                toolbarTitle.setText(title);
            }

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        }
    }

    private void showLogoutConfirmation() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Log Out")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}