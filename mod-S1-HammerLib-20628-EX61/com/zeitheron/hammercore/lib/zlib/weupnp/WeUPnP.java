// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp;

import org.apache.logging.log4j.Logger;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import java.io.IOException;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.weupnp.impl.PortMappingEntry;
import com.zeitheron.hammercore.lib.zlib.weupnp.impl.GatewayDevice;
import java.net.InetAddress;
import java.util.Map;
import com.zeitheron.hammercore.lib.zlib.weupnp.impl.GatewayDiscover;

public class WeUPnP
{
    GatewayDiscover gatewayDiscover;
    Map<InetAddress, GatewayDevice> gateways;
    GatewayDevice valid;
    ThreadLocal<PortMappingEntry> portMapping;
    
    public WeUPnP() {
        this.portMapping = ThreadLocal.withInitial(() -> new PortMappingEntry());
    }
    
    public void setup() {
        this.gatewayDiscover = new GatewayDiscover();
    }
    
    public void discover() throws IOException, SAXException, ParserConfigurationException {
        this.gateways = this.gatewayDiscover.discover();
        for (GatewayDevice gatewayDevice : this.gateways.values()) {}
        this.valid = this.gatewayDiscover.getValidGateway();
    }
    
    public void logFound(final Logger log) {
        if (this.gateways == null) {
            throw new RuntimeException("WeUPnP.discover() wasn't called yet!");
        }
        if (this.gateways.isEmpty()) {
            log.warn("No gateways found");
            log.warn("Stopping weupnp");
        }
        else {
            log.info(this.gateways.size() + " gateway" + ((this.gateways.size() != 1) ? "s" : "") + " found");
            int counter = 0;
            for (final GatewayDevice portMapCount : this.gateways.values()) {
                ++counter;
                log.info("Listing gateway details of device #" + counter + "\n\tFriendly name: " + portMapCount.getFriendlyName() + "\n\tPresentation URL: " + portMapCount.getPresentationURL() + "\n\tModel name: " + portMapCount.getModelName() + "\n\tModel number: " + portMapCount.getModelNumber() + "\n\tLocal interface address: " + portMapCount.getLocalAddress().getHostAddress() + ((this.valid == portMapCount) ? "\n\t::This gateway is going to be used." : ""));
            }
            if (this.valid == null) {
                log.error("Failed to find valid gateway! weUPnP won't work!");
            }
        }
    }
    
    public boolean isAttuned(final EnumProtocol protocol, final int extPort) throws IOException, SAXException {
        return this.valid.getSpecificPortMappingEntry(extPort, protocol.name(), this.portMapping.get());
    }
    
    public AttuneResult attune(final EnumProtocol protocol, final int intPort, final int extPort, final String desc) throws IOException, SAXException {
        return new AttuneResult(this, extPort, intPort, protocol, this.valid.addPortMapping(extPort, intPort, this.valid.getLocalAddress().getHostAddress(), protocol.name(), desc));
    }
    
    public boolean unattune(final EnumProtocol protocol, final int extPort) throws IOException, SAXException {
        return this.valid.deletePortMapping(extPort, protocol.name());
    }
}
