package com.example.loginproces.utils;

import android.text.TextUtils;

public class FormValidator {

    public static boolean validerFormulaire(String nom, String ageStr, String email, String password) {
        try {
            if (TextUtils.isEmpty(nom) || TextUtils.isEmpty(ageStr) || 
                TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                return false;
            }

            int age = Integer.parseInt(ageStr);
            if (age <= 0 || age > 120) {
                return false;
            }

            if (!email.contains("@")) {
                return false;
            }

            if (password.length() < 6) {
                return false;
            }

            return true;
        } catch (NumberFormatException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public static String verifierNom(String nom) {
        if (TextUtils.isEmpty(nom)) {
            return "Le nom ne peut pas être vide";
        }
        return null;
    }

    public static String verifierAge(String ageStr) {
        try {
            if (TextUtils.isEmpty(ageStr)) {
                return "L'âge ne peut pas être vide";
            }
            int age = Integer.parseInt(ageStr);
            if (age <= 0) {
                return "L'âge doit être positif";
            }
            if (age > 120) {
                return "L'âge ne peut pas dépasser 120 ans";
            }
            return null;
        } catch (NumberFormatException e) {
            return "L'âge doit être un nombre valide";
        }
    }

    public static String verifierEmail(String email) {
        if (TextUtils.isEmpty(email)) {
            return "L'email ne peut pas être vide";
        }
        if (!email.contains("@")) {
            return "L'email doit contenir @";
        }
        return null;
    }

    public static String verifierPassword(String password) {
        if (TextUtils.isEmpty(password)) {
            return "Le mot de passe ne peut pas être vide";
        }
        if (password.length() < 6) {
            return "Le mot de passe doit contenir au moins 6 caractères";
        }
        return null;
    }
}
