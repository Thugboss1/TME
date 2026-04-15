// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp;

import org.xml.sax.SAXException;
import java.io.IOException;
import java.util.Map;

public class AttuneResult
{
    private WeUPnP client;
    private int extPort;
    private int intPort;
    private EnumProtocol protocol;
    private Map<String, Object> result;
    
    public AttuneResult(final WeUPnP client, final int extPort, final int intPort, final EnumProtocol protocol, final Map<String, Object> result) {
        this.client = client;
        this.extPort = extPort;
        this.protocol = protocol;
        this.result = result;
        this.intPort = intPort;
    }
    
    public WeUPnP getClient() {
        return this.client;
    }
    
    public int getInternalPort() {
        return this.intPort;
    }
    
    public int getExternalPort() {
        return this.extPort;
    }
    
    public EnumProtocol getProtocol() {
        return this.protocol;
    }
    
    public Map<String, Object> getResult() {
        return this.result;
    }
    
    public String getError() {
        return this.result.get("errorCode") + "";
    }
    
    public boolean isSuccessful() {
        return this.result.get("errorCode") == null;
    }
    
    public boolean undo() throws IOException, SAXException {
        return this.client.unattune(this.protocol, this.extPort);
    }
}
