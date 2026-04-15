// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import java.security.SecureRandom;
import java.security.NoSuchAlgorithmException;
import javax.xml.bind.annotation.adapters.HexBinaryAdapter;
import java.security.MessageDigest;

public final class StringObfuscator
{
    public static boolean matchesHash(final String str, final String hash) {
        return getHash(str).equals(hash);
    }
    
    private static String getHash(final String str) {
        if (str != null) {
            try {
                final MessageDigest md = MessageDigest.getInstance("SHA-256");
                return new HexBinaryAdapter().marshal(md.digest(dontRainbowTableMeOrMySonEverAgain(str).getBytes()));
            }
            catch (final NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return "";
    }
    
    private static String dontRainbowTableMeOrMySonEverAgain(String str) throws NoSuchAlgorithmException {
        str += reverseString(str);
        final SecureRandom rand = SecureRandom.getInstance("SHA1PRNG");
        rand.setSeed(str.getBytes());
        final int l = str.length();
        final int steps = rand.nextInt(l);
        final char[] chrs = str.toCharArray();
        for (int i = 0; i < steps; ++i) {
            final int indA = rand.nextInt(l);
            int indB;
            do {
                indB = rand.nextInt(l);
            } while (indB == indA);
            final char c = (char)(chrs[indA] ^ chrs[indB]);
            chrs[indA] = c;
        }
        return String.copyValueOf(chrs);
    }
    
    private static String reverseString(final String str) {
        return new StringBuilder(str).reverse().toString();
    }
}
