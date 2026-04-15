// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp.impl;

import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.net.DatagramPacket;
import java.net.SocketAddress;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.util.Enumeration;
import java.net.Inet6Address;
import java.net.Inet4Address;
import java.net.NetworkInterface;
import java.util.StringTokenizer;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import java.io.IOException;
import java.net.UnknownHostException;
import java.net.SocketException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.net.InetAddress;
import java.util.Map;

public class GatewayDiscover
{
    public static final int PORT = 1900;
    public static final String IP = "239.255.255.250";
    private int timeout;
    private String[] searchTypes;
    private static final String[] DEFAULT_SEARCH_TYPES;
    private final Map<InetAddress, GatewayDevice> devices;
    
    public GatewayDiscover() {
        this(GatewayDiscover.DEFAULT_SEARCH_TYPES);
    }
    
    public GatewayDiscover(final String st) {
        this(new String[] { st });
    }
    
    public GatewayDiscover(final String[] types) {
        this.timeout = 3000;
        this.devices = new HashMap<InetAddress, GatewayDevice>();
        this.searchTypes = types;
    }
    
    public int getTimeout() {
        return this.timeout;
    }
    
    public void setTimeout(final int milliseconds) {
        this.timeout = milliseconds;
    }
    
    public Map<InetAddress, GatewayDevice> discover() throws SocketException, UnknownHostException, IOException, SAXException, ParserConfigurationException {
        final List ips = this.getLocalInetAddresses(true, false, false);
        for (int i = 0; i < this.searchTypes.length; ++i) {
            final String searchMessage = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nST: " + this.searchTypes[i] + "\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\n\r\n";
            final ArrayList threads = new ArrayList();
            for (final InetAddress thread : ips) {
                final SendDiscoveryThread e = new SendDiscoveryThread(thread, searchMessage);
                threads.add(e);
                e.start();
            }
            for (final SendDiscoveryThread var9 : threads) {
                try {
                    var9.join();
                }
                catch (final InterruptedException ex) {}
            }
            if (!this.devices.isEmpty()) {
                break;
            }
        }
        return this.devices;
    }
    
    private GatewayDevice parseMSearchReply(final byte[] reply) {
        final GatewayDevice device = new GatewayDevice();
        final String replyString = new String(reply);
        final StringTokenizer st = new StringTokenizer(replyString, "\n");
        while (st.hasMoreTokens()) {
            final String line = st.nextToken().trim();
            if (!line.isEmpty() && !line.startsWith("HTTP/1.") && !line.startsWith("NOTIFY *")) {
                String key = line.substring(0, line.indexOf(58));
                String value = (line.length() > key.length() + 1) ? line.substring(key.length() + 1) : null;
                key = key.trim();
                if (value != null) {
                    value = value.trim();
                }
                if (key.compareToIgnoreCase("location") == 0) {
                    device.setLocation(value);
                }
                else {
                    if (key.compareToIgnoreCase("st") != 0) {
                        continue;
                    }
                    device.setSt(value);
                }
            }
        }
        return device;
    }
    
    public GatewayDevice getValidGateway() {
        for (final GatewayDevice device : this.devices.values()) {
            try {
                if (device.isConnected()) {
                    return device;
                }
                continue;
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    public Map getAllGateways() {
        return this.devices;
    }
    
    private List getLocalInetAddresses(final boolean getIPv4, final boolean getIPv6, final boolean sortIPv4BeforeIPv6) {
        final ArrayList arrayIPAddress = new ArrayList();
        int lastIPv4Index = 0;
        Enumeration networkInterfaces;
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        }
        catch (final SocketException var11) {
            return arrayIPAddress;
        }
        if (networkInterfaces == null) {
            return arrayIPAddress;
        }
        while (networkInterfaces.hasMoreElements()) {
            final NetworkInterface card = networkInterfaces.nextElement();
            try {
                if (card.isLoopback() || card.isPointToPoint() || card.isVirtual() || !card.isUp()) {
                    continue;
                }
            }
            catch (final SocketException var12) {
                continue;
            }
            final Enumeration addresses = card.getInetAddresses();
            if (addresses != null) {
                while (addresses.hasMoreElements()) {
                    final InetAddress inetAddress = addresses.nextElement();
                    int index = arrayIPAddress.size();
                    if (getIPv4 && getIPv6) {
                        if (sortIPv4BeforeIPv6 && Inet4Address.class.isInstance(inetAddress)) {
                            index = lastIPv4Index++;
                        }
                    }
                    else {
                        if (getIPv4 && !Inet4Address.class.isInstance(inetAddress)) {
                            continue;
                        }
                        if (getIPv6 && !Inet6Address.class.isInstance(inetAddress)) {
                            continue;
                        }
                    }
                    arrayIPAddress.add(index, inetAddress);
                }
            }
        }
        return arrayIPAddress;
    }
    
    static {
        DEFAULT_SEARCH_TYPES = new String[] { "urn:schemas-upnp-org:device:InternetGatewayDevice:1", "urn:schemas-upnp-org:service:WANIPConnection:1", "urn:schemas-upnp-org:service:WANPPPConnection:1" };
    }
    
    private class SendDiscoveryThread extends Thread
    {
        InetAddress ip;
        String searchMessage;
        
        SendDiscoveryThread(final InetAddress localIP, final String searchMessage) {
            this.ip = localIP;
            this.searchMessage = searchMessage;
        }
        
        @Override
        public void run() {
            DatagramSocket ssdp = null;
            try {
                ssdp = new DatagramSocket(new InetSocketAddress(this.ip, 0));
                final byte[] e = this.searchMessage.getBytes();
                final DatagramPacket ssdpDiscoverPacket = new DatagramPacket(e, e.length);
                ssdpDiscoverPacket.setAddress(InetAddress.getByName("239.255.255.250"));
                ssdpDiscoverPacket.setPort(1900);
                ssdp.send(ssdpDiscoverPacket);
                ssdp.setSoTimeout(GatewayDiscover.this.timeout);
                boolean waitingPacket = true;
                while (waitingPacket) {
                    final DatagramPacket receivePacket = new DatagramPacket(new byte[1536], 1536);
                    try {
                        ssdp.receive(receivePacket);
                        final byte[] ste = new byte[receivePacket.getLength()];
                        System.arraycopy(receivePacket.getData(), 0, ste, 0, receivePacket.getLength());
                        final GatewayDevice gatewayDevice = GatewayDiscover.this.parseMSearchReply(ste);
                        gatewayDevice.setLocalAddress(this.ip);
                        gatewayDevice.loadDescription();
                        if (!Arrays.asList(GatewayDiscover.this.searchTypes).contains(gatewayDevice.getSt())) {
                            continue;
                        }
                        synchronized (GatewayDiscover.this.devices) {
                            GatewayDiscover.this.devices.put(this.ip, gatewayDevice);
                            break;
                        }
                    }
                    catch (final SocketTimeoutException var16) {
                        waitingPacket = false;
                    }
                }
            }
            catch (final Exception ex) {}
            finally {
                if (null != ssdp) {
                    ssdp.close();
                }
            }
        }
    }
}
