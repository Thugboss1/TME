// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io;

import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.NetworkInterface;
import java.net.InetAddress;
import java.util.UUID;

public class IPv6
{
    public static UUID getHardwareUUID() {
        try {
            final InetAddress ip = InetAddress.getLocalHost();
            final NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            return UUID.nameUUIDFromBytes(network.getHardwareAddress());
        }
        catch (final UnknownHostException e) {
            e.printStackTrace();
        }
        catch (final SocketException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    public static String getMACAddr() {
        String mac = "";
        try {
            final InetAddress ip = InetAddress.getLocalHost();
            final NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            final byte[] ha = network.getHardwareAddress();
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < ha.length; ++i) {
                sb.append(String.format("%02X%s", ha[i], (i < ha.length - 1) ? "-" : ""));
            }
            mac = sb.toString();
        }
        catch (final UnknownHostException e) {
            e.printStackTrace();
        }
        catch (final SocketException e2) {
            e2.printStackTrace();
        }
        return mac;
    }
}
