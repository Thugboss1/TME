// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.java;

import java.io.FileInputStream;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.File;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;

public class Hashers
{
    public static final Hashers MD5;
    public static final Hashers SHA1;
    final String algorithm;
    
    public Hashers(final String algorithm) {
        this.algorithm = algorithm;
    }
    
    public String encrypt(final byte[] data) {
        MessageDigest messageDigest = null;
        byte[] digest = new byte[0];
        try {
            messageDigest = MessageDigest.getInstance(this.algorithm);
            messageDigest.reset();
            messageDigest.update(data);
            digest = messageDigest.digest();
        }
        catch (final NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        final BigInteger bigInt = new BigInteger(1, digest);
        String md5Hex;
        for (md5Hex = bigInt.toString(16); md5Hex.length() < 32; md5Hex = "0" + md5Hex) {}
        return md5Hex;
    }
    
    public String encrypt(final String line) {
        return this.encrypt(line.getBytes());
    }
    
    public String createFolderMD5(final String prime) {
        if (!new File(prime).exists()) {
            return "ERROR";
        }
        final ArrayList<String> paths = new ArrayList<String>();
        final ArrayList<String> files = new ArrayList<String>();
        paths.add(prime);
        int lastSize = 0;
        while (paths.size() != lastSize) {
            lastSize = paths.size();
            for (int i = 0; i < paths.size(); ++i) {
                final String p = paths.get(i);
                final File f = new File(p);
                if (f.isDirectory()) {
                    for (final File r : f.listFiles()) {
                        if (r.isDirectory() && !paths.contains(r.getAbsolutePath())) {
                            paths.add(r.getAbsolutePath());
                        }
                        else if (r.isFile() && !files.contains(r.getAbsolutePath())) {
                            files.add(r.getAbsolutePath());
                        }
                    }
                }
                else if (f.isFile() && !files.contains(f.getAbsolutePath())) {
                    files.add(f.getAbsolutePath());
                }
            }
        }
        final StringBuilder b = new StringBuilder();
        for (final String k : files) {
            if (k.equals(prime)) {
                continue;
            }
            try {
                b.append(this.getMD5Checksum(k) + k.substring(prime.length()).replace(File.separatorChar, ' ') + ";");
            }
            catch (final Throwable err) {
                err.printStackTrace(System.out);
            }
        }
        return this.encrypt(b.toString().getBytes());
    }
    
    public byte[] createChecksum(final String filename) throws Exception {
        if (!new File(filename).exists()) {
            byte[] digest = new byte[0];
            try {
                final MessageDigest messageDigest = MessageDigest.getInstance(this.algorithm);
                messageDigest.reset();
                messageDigest.update("0".getBytes());
                digest = messageDigest.digest();
            }
            catch (final NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            return digest;
        }
        final FileInputStream fis = new FileInputStream(filename);
        final byte[] buffer = new byte[1024];
        final MessageDigest complete = MessageDigest.getInstance(this.algorithm);
        int numRead;
        do {
            if ((numRead = fis.read(buffer)) <= 0) {
                continue;
            }
            complete.update(buffer, 0, numRead);
        } while (numRead != -1);
        fis.close();
        return complete.digest();
    }
    
    public String getMD5Checksum(final String filename) {
        byte[] b = null;
        try {
            b = this.createChecksum(filename);
        }
        catch (final Exception e) {
            e.printStackTrace(System.out);
        }
        final BigInteger bigInt = new BigInteger(1, b);
        String md5Hex;
        for (md5Hex = bigInt.toString(16); md5Hex.length() < 32; md5Hex = "0" + md5Hex) {}
        return md5Hex;
    }
    
    static {
        MD5 = new Hashers("MD5");
        SHA1 = new Hashers("SHA1");
    }
}
