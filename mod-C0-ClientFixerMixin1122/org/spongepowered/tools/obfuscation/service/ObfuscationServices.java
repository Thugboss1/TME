// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.tools.obfuscation.service;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import javax.tools.Diagnostic;
import org.spongepowered.tools.obfuscation.ObfuscationType;
import org.spongepowered.tools.obfuscation.interfaces.IMixinAnnotationProcessor;
import java.util.HashSet;
import java.util.Set;
import java.util.ServiceLoader;

public final class ObfuscationServices
{
    private static ObfuscationServices instance;
    private final ServiceLoader<IObfuscationService> serviceLoader;
    private final Set<IObfuscationService> services;
    
    private ObfuscationServices() {
        this.services = new HashSet<IObfuscationService>();
        this.serviceLoader = ServiceLoader.load(IObfuscationService.class, this.getClass().getClassLoader());
    }
    
    public static ObfuscationServices getInstance() {
        if (ObfuscationServices.instance == null) {
            ObfuscationServices.instance = new ObfuscationServices();
        }
        return ObfuscationServices.instance;
    }
    
    public void initProviders(final IMixinAnnotationProcessor ap) {
        boolean defaultIsPresent = false;
        try {
            for (final IObfuscationService service : this.serviceLoader) {
                if (!this.services.contains(service)) {
                    this.services.add(service);
                    final String serviceName = service.getClass().getSimpleName();
                    final Collection<ObfuscationTypeDescriptor> obfTypes = service.getObfuscationTypes(ap);
                    if (obfTypes == null) {
                        continue;
                    }
                    for (final ObfuscationTypeDescriptor obfType : obfTypes) {
                        try {
                            final ObfuscationType type = ObfuscationType.create(obfType, ap);
                            ap.printMessage(Diagnostic.Kind.NOTE, serviceName + " supports type: \"" + type + "\"");
                            defaultIsPresent |= type.isDefault();
                        }
                        catch (final Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            }
        }
        catch (final ServiceConfigurationError serviceError) {
            ap.printMessage(Diagnostic.Kind.ERROR, serviceError.getClass().getSimpleName() + ": " + serviceError.getMessage());
            serviceError.printStackTrace();
        }
        if (!defaultIsPresent) {
            final String defaultEnv = ap.getOption("defaultObfuscationEnv");
            if (defaultEnv == null) {
                ap.printMessage(Diagnostic.Kind.WARNING, "No default obfuscation environment was specified and \"searge\" is not available. Please ensure defaultObfuscationEnv is specified in your build configuration");
            }
            else {
                ap.printMessage(Diagnostic.Kind.WARNING, "Specified default obfuscation environment \"" + defaultEnv.toLowerCase(Locale.ROOT) + "\" was not defined. This probably means your build configuration is out of date or a required service is missing");
            }
        }
    }
    
    public Set<String> getSupportedOptions() {
        final Set<String> supportedOptions = new HashSet<String>();
        for (final IObfuscationService provider : this.services) {
            final Set<String> options = provider.getSupportedOptions();
            if (options != null) {
                supportedOptions.addAll(options);
            }
        }
        return supportedOptions;
    }
    
    public IObfuscationService getService(final Class<? extends IObfuscationService> serviceClass) {
        for (final IObfuscationService service : this.services) {
            if (serviceClass.getName().equals(service.getClass().getName())) {
                return service;
            }
        }
        return null;
    }
}
