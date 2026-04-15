// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.EnumSet;
import de.keksuccino.konkrete.json.jsonpath.internal.DefaultsImpl;
import java.util.Collection;
import java.util.Set;
import de.keksuccino.konkrete.json.jsonpath.spi.mapper.MappingProvider;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;

public class Configuration
{
    private static Defaults DEFAULTS;
    private final JsonProvider jsonProvider;
    private final MappingProvider mappingProvider;
    private final Set<Option> options;
    private final Collection<EvaluationListener> evaluationListeners;
    
    public static synchronized void setDefaults(final Defaults defaults) {
        Configuration.DEFAULTS = defaults;
    }
    
    private static Defaults getEffectiveDefaults() {
        if (Configuration.DEFAULTS == null) {
            return DefaultsImpl.INSTANCE;
        }
        return Configuration.DEFAULTS;
    }
    
    private Configuration(final JsonProvider jsonProvider, final MappingProvider mappingProvider, final EnumSet<Option> options, final Collection<EvaluationListener> evaluationListeners) {
        Utils.notNull(jsonProvider, "jsonProvider can not be null");
        Utils.notNull(mappingProvider, "mappingProvider can not be null");
        Utils.notNull(options, "setOptions can not be null");
        Utils.notNull(evaluationListeners, "evaluationListeners can not be null");
        this.jsonProvider = jsonProvider;
        this.mappingProvider = mappingProvider;
        this.options = Collections.unmodifiableSet((Set<? extends Option>)options);
        this.evaluationListeners = Collections.unmodifiableCollection((Collection<? extends EvaluationListener>)evaluationListeners);
    }
    
    public Configuration addEvaluationListeners(final EvaluationListener... evaluationListener) {
        return builder().jsonProvider(this.jsonProvider).mappingProvider(this.mappingProvider).options(this.options).evaluationListener(evaluationListener).build();
    }
    
    public Configuration setEvaluationListeners(final EvaluationListener... evaluationListener) {
        return builder().jsonProvider(this.jsonProvider).mappingProvider(this.mappingProvider).options(this.options).evaluationListener(evaluationListener).build();
    }
    
    public Collection<EvaluationListener> getEvaluationListeners() {
        return this.evaluationListeners;
    }
    
    public Configuration jsonProvider(final JsonProvider newJsonProvider) {
        return builder().jsonProvider(newJsonProvider).mappingProvider(this.mappingProvider).options(this.options).evaluationListener(this.evaluationListeners).build();
    }
    
    public JsonProvider jsonProvider() {
        return this.jsonProvider;
    }
    
    public Configuration mappingProvider(final MappingProvider newMappingProvider) {
        return builder().jsonProvider(this.jsonProvider).mappingProvider(newMappingProvider).options(this.options).evaluationListener(this.evaluationListeners).build();
    }
    
    public MappingProvider mappingProvider() {
        return this.mappingProvider;
    }
    
    public Configuration addOptions(final Option... options) {
        final EnumSet<Option> opts = EnumSet.noneOf(Option.class);
        opts.addAll((Collection<?>)this.options);
        opts.addAll((Collection<?>)Arrays.asList(options));
        return builder().jsonProvider(this.jsonProvider).mappingProvider(this.mappingProvider).options(opts).evaluationListener(this.evaluationListeners).build();
    }
    
    public Configuration setOptions(final Option... options) {
        return builder().jsonProvider(this.jsonProvider).mappingProvider(this.mappingProvider).options(options).evaluationListener(this.evaluationListeners).build();
    }
    
    public Set<Option> getOptions() {
        return this.options;
    }
    
    public boolean containsOption(final Option option) {
        return this.options.contains(option);
    }
    
    public static Configuration defaultConfiguration() {
        final Defaults defaults = getEffectiveDefaults();
        return builder().jsonProvider(defaults.jsonProvider()).options(defaults.options()).build();
    }
    
    public static ConfigurationBuilder builder() {
        return new ConfigurationBuilder();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Configuration that = (Configuration)o;
        return this.jsonProvider.getClass() == that.jsonProvider.getClass() && this.mappingProvider.getClass() == that.mappingProvider.getClass() && Objects.equals(this.options, that.options);
    }
    
    static {
        Configuration.DEFAULTS = null;
    }
    
    public static class ConfigurationBuilder
    {
        private JsonProvider jsonProvider;
        private MappingProvider mappingProvider;
        private EnumSet<Option> options;
        private Collection<EvaluationListener> evaluationListener;
        
        public ConfigurationBuilder() {
            this.options = EnumSet.noneOf(Option.class);
            this.evaluationListener = new ArrayList<EvaluationListener>();
        }
        
        public ConfigurationBuilder jsonProvider(final JsonProvider provider) {
            this.jsonProvider = provider;
            return this;
        }
        
        public ConfigurationBuilder mappingProvider(final MappingProvider provider) {
            this.mappingProvider = provider;
            return this;
        }
        
        public ConfigurationBuilder options(final Option... flags) {
            if (flags.length > 0) {
                this.options.addAll((Collection<?>)Arrays.asList(flags));
            }
            return this;
        }
        
        public ConfigurationBuilder options(final Set<Option> options) {
            this.options.addAll((Collection<?>)options);
            return this;
        }
        
        public ConfigurationBuilder evaluationListener(final EvaluationListener... listener) {
            this.evaluationListener = Arrays.asList(listener);
            return this;
        }
        
        public ConfigurationBuilder evaluationListener(final Collection<EvaluationListener> listeners) {
            this.evaluationListener = (Collection<EvaluationListener>)((listeners == null) ? Collections.emptyList() : listeners);
            return this;
        }
        
        public Configuration build() {
            if (this.jsonProvider == null || this.mappingProvider == null) {
                final Defaults defaults = getEffectiveDefaults();
                if (this.jsonProvider == null) {
                    this.jsonProvider = defaults.jsonProvider();
                }
                if (this.mappingProvider == null) {
                    this.mappingProvider = defaults.mappingProvider();
                }
            }
            return new Configuration(this.jsonProvider, this.mappingProvider, this.options, this.evaluationListener, null);
        }
    }
    
    public interface Defaults
    {
        JsonProvider jsonProvider();
        
        Set<Option> options();
        
        MappingProvider mappingProvider();
    }
}
