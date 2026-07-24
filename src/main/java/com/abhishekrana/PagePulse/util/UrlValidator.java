package com.abhishekrana.PagePulse.util;

import java.net.URI;
import java.net.URL;

public class UrlValidator {
    public static boolean isValid(String url) {
        try {
            URI uri = new URI(url);
            return uri.getScheme() != null &&
                    (uri.getScheme().equals("http") || uri.getScheme().equals("https"));
        } catch (Exception e) {
            return false;
        }
    }
}
