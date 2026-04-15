// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.service;

import org.apache.logging.log4j.LogManager;
import java.util.List;
import com.google.common.base.Joiner;
import java.util.ServiceConfigurationError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;
import java.util.ServiceLoader;
import org.apache.logging.log4j.Logger;

public final class MixinService
{
    private static final Logger logger;
    private static MixinService instance;
    private ServiceLoader<IMixinServiceBootstrap> bootstrapServiceLoader;
    private final Set<String> bootedServices;
    private ServiceLoader<IMixinService> serviceLoader;
    private IMixinService service;
    private IGlobalPropertyService propertyService;
    
    private MixinService() {
        this.bootedServices = new HashSet<String>();
        this.service = null;
        this.runBootServices();
    }
    
    private void runBootServices() {
        this.bootstrapServiceLoader = ServiceLoader.load(IMixinServiceBootstrap.class, this.getClass().getClassLoader());
        final Iterator<IMixinServiceBootstrap> iter = this.bootstrapServiceLoader.iterator();
        while (iter.hasNext()) {
            try {
                final IMixinServiceBootstrap bootService = iter.next();
                bootService.bootstrap();
                this.bootedServices.add(bootService.getServiceClassName());
            }
            catch (final ServiceInitialisationException ex) {
                MixinService.logger.debug("Mixin bootstrap service {} is not available: {}", new Object[] { ex.getStackTrace()[0].getClassName(), ex.getMessage() });
            }
            catch (final Throwable th) {
                MixinService.logger.debug("Catching {}:{} initialising service", new Object[] { th.getClass().getName(), th.getMessage(), th });
            }
        }
    }
    
    private static MixinService getInstance() {
        if (MixinService.instance == null) {
            MixinService.instance = new MixinService();
        }
        return MixinService.instance;
    }
    
    public static void boot() {
        getInstance();
    }
    
    public static IMixinService getService() {
        return getInstance().getServiceInstance();
    }
    
    private synchronized IMixinService getServiceInstance() {
        if (this.service == null) {
            this.service = this.initService();
        }
        return this.service;
    }
    
    private IMixinService initService() {
        this.serviceLoader = ServiceLoader.load(IMixinService.class, this.getClass().getClassLoader());
        final Iterator<IMixinService> iter = this.serviceLoader.iterator();
        final List<String> badServices = new ArrayList<String>();
        int brokenServiceCount = 0;
        while (iter.hasNext()) {
            try {
                final IMixinService service = iter.next();
                if (this.bootedServices.contains(service.getClass().getName())) {
                    MixinService.logger.debug("MixinService [{}] was successfully booted in {}", new Object[] { service.getName(), this.getClass().getClassLoader() });
                }
                if (service.isValid()) {
                    return service;
                }
                MixinService.logger.debug("MixinService [{}] is not valid", new Object[] { service.getName() });
                badServices.add(String.format("INVALID[%s]", service.getName()));
            }
            catch (final ServiceConfigurationError sce) {
                ++brokenServiceCount;
            }
            catch (final Throwable th) {
                final String faultingClassName = th.getStackTrace()[0].getClassName();
                MixinService.logger.debug("MixinService [{}] failed initialisation: {}", new Object[] { faultingClassName, th.getMessage() });
                final int pos = faultingClassName.lastIndexOf(46);
                badServices.add(String.format("ERROR[%s]", (pos < 0) ? faultingClassName : faultingClassName.substring(pos + 1)));
            }
        }
        final String brokenServiceNote = (brokenServiceCount == 0) ? "" : (" and " + brokenServiceCount + " other invalid services.");
        throw new ServiceNotAvailableError("No mixin host service is available. Services: " + Joiner.on(", ").join((Iterable)badServices) + brokenServiceNote);
    }
    
    public static IGlobalPropertyService getGlobalPropertyService() {
        return getInstance().getGlobalPropertyServiceInstance();
    }
    
    private IGlobalPropertyService getGlobalPropertyServiceInstance() {
        if (this.propertyService == null) {
            this.propertyService = this.initPropertyService();
        }
        return this.propertyService;
    }
    
    private IGlobalPropertyService initPropertyService() {
        final ServiceLoader<IGlobalPropertyService> serviceLoader = ServiceLoader.load(IGlobalPropertyService.class, this.getClass().getClassLoader());
        final Iterator<IGlobalPropertyService> iter = serviceLoader.iterator();
        while (iter.hasNext()) {
            try {
                final IGlobalPropertyService service = iter.next();
                return service;
            }
            catch (final ServiceConfigurationError serviceConfigurationError) {
                continue;
            }
            catch (final Throwable t) {
                continue;
            }
            break;
        }
        throw new ServiceNotAvailableError("No mixin global property service is available");
    }
    
    static {
        logger = LogManager.getLogger("mixin");
    }
}
