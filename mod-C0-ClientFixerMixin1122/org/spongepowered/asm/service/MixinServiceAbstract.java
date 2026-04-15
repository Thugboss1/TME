// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.service;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.util.IConsumer;
import org.spongepowered.asm.launch.platform.IMixinPlatformAgent;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import org.spongepowered.asm.launch.platform.container.IContainerHandle;
import java.util.Collection;
import java.util.Iterator;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.launch.platform.IMixinPlatformServiceAgent;
import java.util.List;
import org.spongepowered.asm.util.ReEntranceLock;
import org.apache.logging.log4j.Logger;

public abstract class MixinServiceAbstract implements IMixinService
{
    protected static final String LAUNCH_PACKAGE = "org.spongepowered.asm.launch.";
    protected static final String MIXIN_PACKAGE = "org.spongepowered.asm.mixin.";
    protected static final Logger logger;
    protected final ReEntranceLock lock;
    private List<IMixinPlatformServiceAgent> serviceAgents;
    private String sideName;
    
    public MixinServiceAbstract() {
        this.lock = new ReEntranceLock(1);
    }
    
    @Override
    public void prepare() {
    }
    
    @Override
    public MixinEnvironment.Phase getInitialPhase() {
        return MixinEnvironment.Phase.PREINIT;
    }
    
    @Override
    public MixinEnvironment.CompatibilityLevel getMinCompatibilityLevel() {
        return null;
    }
    
    @Override
    public MixinEnvironment.CompatibilityLevel getMaxCompatibilityLevel() {
        return null;
    }
    
    @Override
    public void beginPhase() {
    }
    
    @Override
    public void checkEnv(final Object bootSource) {
    }
    
    @Override
    public void init() {
        for (final IMixinPlatformServiceAgent agent : this.getServiceAgents()) {
            agent.init();
        }
    }
    
    @Override
    public ReEntranceLock getReEntranceLock() {
        return this.lock;
    }
    
    @Override
    public Collection<IContainerHandle> getMixinContainers() {
        final ImmutableList.Builder<IContainerHandle> list = (ImmutableList.Builder<IContainerHandle>)ImmutableList.builder();
        this.getContainersFromAgents(list);
        return (Collection<IContainerHandle>)list.build();
    }
    
    protected final void getContainersFromAgents(final ImmutableList.Builder<IContainerHandle> list) {
        for (final IMixinPlatformServiceAgent agent : this.getServiceAgents()) {
            final Collection<IContainerHandle> containers = agent.getMixinContainers();
            if (containers != null) {
                list.addAll((Iterable)containers);
            }
        }
    }
    
    @Override
    public final String getSideName() {
        if (this.sideName != null) {
            return this.sideName;
        }
        for (final IMixinPlatformServiceAgent agent : this.getServiceAgents()) {
            try {
                final String side = agent.getSideName();
                if (side != null) {
                    return this.sideName = side;
                }
                continue;
            }
            catch (final Exception ex) {
                MixinServiceAbstract.logger.catching((Throwable)ex);
            }
        }
        return "UNKNOWN";
    }
    
    private List<IMixinPlatformServiceAgent> getServiceAgents() {
        if (this.serviceAgents != null) {
            return this.serviceAgents;
        }
        this.serviceAgents = new ArrayList<IMixinPlatformServiceAgent>();
        for (final String agentClassName : this.getPlatformAgents()) {
            try {
                final Class<IMixinPlatformAgent> agentClass = (Class<IMixinPlatformAgent>)this.getClassProvider().findClass(agentClassName, false);
                final IMixinPlatformAgent agent = agentClass.newInstance();
                if (!(agent instanceof IMixinPlatformServiceAgent)) {
                    continue;
                }
                this.serviceAgents.add((IMixinPlatformServiceAgent)agent);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        return this.serviceAgents;
    }
    
    @Deprecated
    public void wire(final MixinEnvironment.Phase phase, final IConsumer<MixinEnvironment.Phase> phaseConsumer) {
        for (final IMixinPlatformServiceAgent agent : this.getServiceAgents()) {
            agent.wire(phase, phaseConsumer);
        }
    }
    
    @Deprecated
    public void unwire() {
        for (final IMixinPlatformServiceAgent agent : this.getServiceAgents()) {
            agent.unwire();
        }
    }
    
    static {
        logger = LogManager.getLogger("mixin");
    }
}
