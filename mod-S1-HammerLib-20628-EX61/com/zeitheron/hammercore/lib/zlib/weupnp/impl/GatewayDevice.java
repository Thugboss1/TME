// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp.impl;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.HashMap;
import java.net.HttpURLConnection;
import java.util.Map;
import java.io.IOException;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import java.net.URLConnection;
import org.xml.sax.InputSource;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.XMLReaderFactory;
import java.net.URL;
import java.net.InetAddress;

public class GatewayDevice
{
    private String st;
    private String location;
    private String serviceType;
    private String serviceTypeCIF;
    private String urlBase;
    private String controlURL;
    private String controlURLCIF;
    private String eventSubURL;
    private String eventSubURLCIF;
    private String sCPDURL;
    private String sCPDURLCIF;
    private String deviceType;
    private String deviceTypeCIF;
    private String friendlyName;
    private String manufacturer;
    private String modelDescription;
    private String presentationURL;
    private InetAddress localAddress;
    private String modelNumber;
    private String modelName;
    private static int httpReadTimeout;
    
    public void loadDescription() throws SAXException, IOException {
        final URLConnection urlConn = new URL(this.getLocation()).openConnection();
        urlConn.setReadTimeout(GatewayDevice.httpReadTimeout);
        final XMLReader parser = XMLReaderFactory.createXMLReader();
        parser.setContentHandler(new GatewayDeviceHandler(this));
        parser.parse(new InputSource(urlConn.getInputStream()));
        String ipConDescURL;
        if (this.urlBase != null && this.urlBase.trim().length() > 0) {
            ipConDescURL = this.urlBase;
        }
        else {
            ipConDescURL = this.location;
        }
        final int lastSlashIndex = ipConDescURL.indexOf(47, 7);
        if (lastSlashIndex > 0) {
            ipConDescURL = ipConDescURL.substring(0, lastSlashIndex);
        }
        this.sCPDURL = this.copyOrCatUrl(ipConDescURL, this.sCPDURL);
        this.controlURL = this.copyOrCatUrl(ipConDescURL, this.controlURL);
        this.controlURLCIF = this.copyOrCatUrl(ipConDescURL, this.controlURLCIF);
        this.presentationURL = this.copyOrCatUrl(ipConDescURL, this.presentationURL);
    }
    
    public static Map<String, Object> simpleUPnPcommand(final String url, final String service, final String action, final Map args) throws IOException, SAXException {
        final String soapAction = "\"" + service + "#" + action + "\"";
        final StringBuilder soapBody = new StringBuilder();
        soapBody.append("<?xml version=\"1.0\"?>\r\n<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\" SOAP-ENV:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><SOAP-ENV:Body><m:" + action + " xmlns:m=\"" + service + "\">");
        if (args != null && args.size() > 0) {
            final Set postUrl = args.entrySet();
            for (final Map.Entry soapBodyBytes : postUrl) {
                soapBody.append("<" + soapBodyBytes.getKey() + ">" + soapBodyBytes.getValue() + "</" + soapBodyBytes.getKey() + ">");
            }
        }
        soapBody.append("</m:" + action + ">");
        soapBody.append("</SOAP-ENV:Body></SOAP-ENV:Envelope>");
        final URL postUrl2 = new URL(url);
        final HttpURLConnection conn2 = (HttpURLConnection)postUrl2.openConnection();
        conn2.setRequestMethod("POST");
        conn2.setConnectTimeout(GatewayDevice.httpReadTimeout);
        conn2.setReadTimeout(GatewayDevice.httpReadTimeout);
        conn2.setDoOutput(true);
        conn2.setRequestProperty("Content-Type", "text/xml");
        conn2.setRequestProperty("SOAPAction", soapAction);
        conn2.setRequestProperty("Connection", "Close");
        final byte[] soapBodyBytes2 = soapBody.toString().getBytes();
        conn2.setRequestProperty("Content-Length", String.valueOf(soapBodyBytes2.length));
        conn2.getOutputStream().write(soapBodyBytes2);
        final HashMap<String, Object> nameValue = new HashMap<String, Object>();
        final XMLReader parser = XMLReaderFactory.createXMLReader();
        parser.setContentHandler(new NameValueHandler(nameValue));
        if (conn2.getResponseCode() == 500) {
            try {
                parser.parse(new InputSource(conn2.getErrorStream()));
            }
            catch (final SAXException ex) {}
            conn2.disconnect();
            return nameValue;
        }
        parser.parse(new InputSource(conn2.getInputStream()));
        conn2.disconnect();
        return nameValue;
    }
    
    public boolean isConnected() throws IOException, SAXException {
        final Map nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "GetStatusInfo", null);
        final String connectionStatus = nameValue.get("NewConnectionStatus");
        return connectionStatus != null && connectionStatus.equalsIgnoreCase("Connected");
    }
    
    public String getExternalIPAddress() throws IOException, SAXException {
        final Map nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "GetExternalIPAddress", null);
        return nameValue.get("NewExternalIPAddress");
    }
    
    public Map<String, Object> addPortMapping(final int externalPort, final int internalPort, final String internalClient, final String protocol, final String description) throws IOException, SAXException {
        final LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
        args.put("NewRemoteHost", "");
        args.put("NewExternalPort", Integer.toString(externalPort));
        args.put("NewProtocol", protocol);
        args.put("NewInternalPort", Integer.toString(internalPort));
        args.put("NewInternalClient", internalClient);
        args.put("NewEnabled", Integer.toString(1));
        args.put("NewPortMappingDescription", description);
        args.put("NewLeaseDuration", Integer.toString(0));
        final Map<String, Object> nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "AddPortMapping", args);
        return nameValue;
    }
    
    public boolean getSpecificPortMappingEntry(final int externalPort, final String protocol, final PortMappingEntry portMappingEntry) throws IOException, SAXException {
        portMappingEntry.setExternalPort(externalPort);
        portMappingEntry.setProtocol(protocol);
        final LinkedHashMap args = new LinkedHashMap();
        args.put("NewRemoteHost", "");
        args.put("NewExternalPort", Integer.toString(externalPort));
        args.put("NewProtocol", protocol);
        final Map nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "GetSpecificPortMappingEntry", args);
        if (nameValue.isEmpty() || nameValue.containsKey("errorCode")) {
            return false;
        }
        if (nameValue.containsKey("NewInternalClient") && nameValue.containsKey("NewInternalPort")) {
            portMappingEntry.setProtocol(protocol);
            portMappingEntry.setEnabled(nameValue.get("NewEnabled"));
            portMappingEntry.setInternalClient(nameValue.get("NewInternalClient"));
            portMappingEntry.setExternalPort(externalPort);
            portMappingEntry.setPortMappingDescription(nameValue.get("NewPortMappingDescription"));
            portMappingEntry.setRemoteHost(nameValue.get("NewRemoteHost"));
            try {
                portMappingEntry.setInternalPort(Integer.parseInt(nameValue.get("NewInternalPort")));
            }
            catch (final NumberFormatException ex) {}
            return true;
        }
        return false;
    }
    
    public boolean getGenericPortMappingEntry(final int index, final PortMappingEntry portMappingEntry) throws IOException, SAXException {
        final LinkedHashMap args = new LinkedHashMap();
        args.put("NewPortMappingIndex", Integer.toString(index));
        final Map nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "GetGenericPortMappingEntry", args);
        if (!nameValue.isEmpty() && !nameValue.containsKey("errorCode")) {
            portMappingEntry.setRemoteHost(nameValue.get("NewRemoteHost"));
            portMappingEntry.setInternalClient(nameValue.get("NewInternalClient"));
            portMappingEntry.setProtocol(nameValue.get("NewProtocol"));
            portMappingEntry.setEnabled(nameValue.get("NewEnabled"));
            portMappingEntry.setPortMappingDescription(nameValue.get("NewPortMappingDescription"));
            try {
                portMappingEntry.setInternalPort(Integer.parseInt(nameValue.get("NewInternalPort")));
            }
            catch (final Exception ex) {}
            try {
                portMappingEntry.setExternalPort(Integer.parseInt(nameValue.get("NewExternalPort")));
            }
            catch (final Exception ex2) {}
            return true;
        }
        return false;
    }
    
    public Integer getPortMappingNumberOfEntries() throws IOException, SAXException {
        final Map nameValue = simpleUPnPcommand(this.controlURL, this.serviceType, "GetPortMappingNumberOfEntries", null);
        Integer portMappingNumber = null;
        try {
            portMappingNumber = Integer.valueOf(nameValue.get("NewPortMappingNumberOfEntries"));
        }
        catch (final Exception ex) {}
        return portMappingNumber;
    }
    
    public boolean deletePortMapping(final int externalPort, final String protocol) throws IOException, SAXException {
        final LinkedHashMap args = new LinkedHashMap();
        args.put("NewRemoteHost", "");
        args.put("NewExternalPort", Integer.toString(externalPort));
        args.put("NewProtocol", protocol);
        simpleUPnPcommand(this.controlURL, this.serviceType, "DeletePortMapping", args);
        return true;
    }
    
    public InetAddress getLocalAddress() {
        return this.localAddress;
    }
    
    public void setLocalAddress(final InetAddress localAddress) {
        this.localAddress = localAddress;
    }
    
    public String getSt() {
        return this.st;
    }
    
    public void setSt(final String st) {
        this.st = st;
    }
    
    public String getLocation() {
        return this.location;
    }
    
    public void setLocation(final String location) {
        this.location = location;
    }
    
    public String getServiceType() {
        return this.serviceType;
    }
    
    public void setServiceType(final String serviceType) {
        this.serviceType = serviceType;
    }
    
    public String getServiceTypeCIF() {
        return this.serviceTypeCIF;
    }
    
    public void setServiceTypeCIF(final String serviceTypeCIF) {
        this.serviceTypeCIF = serviceTypeCIF;
    }
    
    public String getControlURL() {
        return this.controlURL;
    }
    
    public void setControlURL(final String controlURL) {
        this.controlURL = controlURL;
    }
    
    public String getControlURLCIF() {
        return this.controlURLCIF;
    }
    
    public void setControlURLCIF(final String controlURLCIF) {
        this.controlURLCIF = controlURLCIF;
    }
    
    public String getEventSubURL() {
        return this.eventSubURL;
    }
    
    public void setEventSubURL(final String eventSubURL) {
        this.eventSubURL = eventSubURL;
    }
    
    public String getEventSubURLCIF() {
        return this.eventSubURLCIF;
    }
    
    public void setEventSubURLCIF(final String eventSubURLCIF) {
        this.eventSubURLCIF = eventSubURLCIF;
    }
    
    public String getSCPDURL() {
        return this.sCPDURL;
    }
    
    public void setSCPDURL(final String sCPDURL) {
        this.sCPDURL = sCPDURL;
    }
    
    public String getSCPDURLCIF() {
        return this.sCPDURLCIF;
    }
    
    public void setSCPDURLCIF(final String sCPDURLCIF) {
        this.sCPDURLCIF = sCPDURLCIF;
    }
    
    public String getDeviceType() {
        return this.deviceType;
    }
    
    public void setDeviceType(final String deviceType) {
        this.deviceType = deviceType;
    }
    
    public String getDeviceTypeCIF() {
        return this.deviceTypeCIF;
    }
    
    public void setDeviceTypeCIF(final String deviceTypeCIF) {
        this.deviceTypeCIF = deviceTypeCIF;
    }
    
    public String getURLBase() {
        return this.urlBase;
    }
    
    public void setURLBase(final String uRLBase) {
        this.urlBase = uRLBase;
    }
    
    public String getFriendlyName() {
        return this.friendlyName;
    }
    
    public void setFriendlyName(final String friendlyName) {
        this.friendlyName = friendlyName;
    }
    
    public String getManufacturer() {
        return this.manufacturer;
    }
    
    public void setManufacturer(final String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public String getModelDescription() {
        return this.modelDescription;
    }
    
    public void setModelDescription(final String modelDescription) {
        this.modelDescription = modelDescription;
    }
    
    public String getPresentationURL() {
        return this.presentationURL;
    }
    
    public void setPresentationURL(final String presentationURL) {
        this.presentationURL = presentationURL;
    }
    
    public String getModelName() {
        return this.modelName;
    }
    
    public void setModelName(final String modelName) {
        this.modelName = modelName;
    }
    
    public String getModelNumber() {
        return this.modelNumber;
    }
    
    public void setModelNumber(final String modelNumber) {
        this.modelNumber = modelNumber;
    }
    
    public static int getHttpReadTimeout() {
        return GatewayDevice.httpReadTimeout;
    }
    
    public static void setHttpReadTimeout(final int milliseconds) {
        GatewayDevice.httpReadTimeout = milliseconds;
    }
    
    private String copyOrCatUrl(String dst, final String src) {
        if (src != null) {
            if (src.startsWith("http://")) {
                dst = src;
            }
            else {
                if (!src.startsWith("/")) {
                    dst += "/";
                }
                dst += src;
            }
        }
        return dst;
    }
    
    static {
        GatewayDevice.httpReadTimeout = 7000;
    }
}
