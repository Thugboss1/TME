// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration;

import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
import java.util.ArrayList;
import java.util.Collection;

public enum IntegrationRegistry
{
    INSTANCE;
    
    private final Collection<IntegrationNode> modules;
    
    private IntegrationRegistry() {
        this.modules = new ArrayList<IntegrationNode>();
    }
    
    public void add(final IntegrationType type) {
        if (type.side == IntegrationSide.CLIENT && FMLLaunchHandler.side() == Side.SERVER) {
            return;
        }
        if (type.side == IntegrationSide.SERVER && FMLLaunchHandler.side() == Side.CLIENT) {
            return;
        }
        this.modules.add(new IntegrationNode(type.dspName, type.modID, type));
    }
    
    public void preInit() {
        for (final IntegrationNode node : this.modules) {
            node.call(IntegrationStage.PRE_INIT);
        }
    }
    
    public void init() {
        for (final IntegrationNode node : this.modules) {
            node.call(IntegrationStage.INIT);
        }
    }
    
    public void postInit() {
        for (final IntegrationNode node : this.modules) {
            node.call(IntegrationStage.POST_INIT);
        }
    }
    
    public String getStatus() {
        final StringBuilder builder = new StringBuilder(this.modules.size() * 3);
        for (final IntegrationNode node : this.modules) {
            if (builder.length() != 0) {
                builder.append(", ");
            }
            final String integrationState = node.getType() + ":" + ((node.getState() == IntegrationStage.FAILED) ? "OFF" : "ON");
            builder.append(integrationState);
        }
        return builder.toString();
    }
    
    public boolean isEnabled(final IntegrationType name) {
        for (final IntegrationNode node : this.modules) {
            if (node.getType() == name) {
                return node.isActive();
            }
        }
        return false;
    }
}
