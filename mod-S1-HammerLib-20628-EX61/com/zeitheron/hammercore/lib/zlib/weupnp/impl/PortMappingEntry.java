// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp.impl;

public class PortMappingEntry
{
    private int internalPort;
    private int externalPort;
    private String remoteHost;
    private String internalClient;
    private String protocol;
    private String enabled;
    private String portMappingDescription;
    
    public int getInternalPort() {
        return this.internalPort;
    }
    
    public void setInternalPort(final int internalPort) {
        this.internalPort = internalPort;
    }
    
    public int getExternalPort() {
        return this.externalPort;
    }
    
    public void setExternalPort(final int externalPort) {
        this.externalPort = externalPort;
    }
    
    public String getRemoteHost() {
        return this.remoteHost;
    }
    
    public void setRemoteHost(final String remoteHost) {
        this.remoteHost = remoteHost;
    }
    
    public String getInternalClient() {
        return this.internalClient;
    }
    
    public void setInternalClient(final String internalClient) {
        this.internalClient = internalClient;
    }
    
    public String getProtocol() {
        return this.protocol;
    }
    
    public void setProtocol(final String protocol) {
        this.protocol = protocol;
    }
    
    public String getEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final String enabled) {
        this.enabled = enabled;
    }
    
    public String getPortMappingDescription() {
        return this.portMappingDescription;
    }
    
    public void setPortMappingDescription(final String portMappingDescription) {
        this.portMappingDescription = portMappingDescription;
    }
}
