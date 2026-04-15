// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

import java.util.Map;
import java.io.Reader;
import cofh.shade.com.typesafe.config.impl.Parseable;
import java.util.Properties;
import cofh.shade.com.typesafe.config.impl.ConfigImpl;
import java.util.concurrent.Callable;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.File;

public final class ConfigFactory
{
    private ConfigFactory() {
    }
    
    public static Config load(final String resourceBasename) {
        return load(resourceBasename, ConfigParseOptions.defaults(), ConfigResolveOptions.defaults());
    }
    
    public static Config load(final ClassLoader loader, final String resourceBasename) {
        return load(resourceBasename, ConfigParseOptions.defaults().setClassLoader(loader), ConfigResolveOptions.defaults());
    }
    
    public static Config load(final String resourceBasename, final ConfigParseOptions parseOptions, final ConfigResolveOptions resolveOptions) {
        final ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "load");
        final Config appConfig = parseResourcesAnySyntax(resourceBasename, withLoader);
        return load(withLoader.getClassLoader(), appConfig, resolveOptions);
    }
    
    public static Config load(final ClassLoader loader, final String resourceBasename, final ConfigParseOptions parseOptions, final ConfigResolveOptions resolveOptions) {
        return load(resourceBasename, parseOptions.setClassLoader(loader), resolveOptions);
    }
    
    private static ClassLoader checkedContextClassLoader(final String methodName) {
        final ClassLoader loader = Thread.currentThread().getContextClassLoader();
        if (loader == null) {
            throw new ConfigException.BugOrBroken("Context class loader is not set for the current thread; if Thread.currentThread().getContextClassLoader() returns null, you must pass a ClassLoader explicitly to ConfigFactory." + methodName);
        }
        return loader;
    }
    
    private static ConfigParseOptions ensureClassLoader(final ConfigParseOptions options, final String methodName) {
        if (options.getClassLoader() == null) {
            return options.setClassLoader(checkedContextClassLoader(methodName));
        }
        return options;
    }
    
    public static Config load(final Config config) {
        return load(checkedContextClassLoader("load"), config);
    }
    
    public static Config load(final ClassLoader loader, final Config config) {
        return load(loader, config, ConfigResolveOptions.defaults());
    }
    
    public static Config load(final Config config, final ConfigResolveOptions resolveOptions) {
        return load(checkedContextClassLoader("load"), config, resolveOptions);
    }
    
    public static Config load(final ClassLoader loader, final Config config, final ConfigResolveOptions resolveOptions) {
        return defaultOverrides(loader).withFallback((ConfigMergeable)config).withFallback((ConfigMergeable)defaultReference(loader)).resolve(resolveOptions);
    }
    
    private static Config loadDefaultConfig(final ConfigParseOptions parseOptions, final ConfigResolveOptions resolveOptions) {
        final ClassLoader loader = parseOptions.getClassLoader();
        if (loader == null) {
            throw new ConfigException.BugOrBroken("ClassLoader should have been set here; bug in ConfigFactory. (You can probably work around this bug by passing in a class loader or calling currentThread().setContextClassLoader() though.)");
        }
        int specified = 0;
        String resource = System.getProperty("config.resource");
        if (resource != null) {
            ++specified;
        }
        final String file = System.getProperty("config.file");
        if (file != null) {
            ++specified;
        }
        final String url = System.getProperty("config.url");
        if (url != null) {
            ++specified;
        }
        if (specified == 0) {
            return load(loader, "application", parseOptions, resolveOptions);
        }
        if (specified > 1) {
            throw new ConfigException.Generic("You set more than one of config.file='" + file + "', config.url='" + url + "', config.resource='" + resource + "'; don't know which one to use!");
        }
        final ConfigParseOptions overrideOptions = parseOptions.setAllowMissing(false);
        if (resource != null) {
            if (resource.startsWith("/")) {
                resource = resource.substring(1);
            }
            final Config parsedResources = parseResources(loader, resource, overrideOptions);
            return load(loader, parsedResources, resolveOptions);
        }
        if (file != null) {
            final Config parsedFile = parseFile(new File(file), overrideOptions);
            return load(loader, parsedFile, resolveOptions);
        }
        try {
            final Config parsedURL = parseURL(new URL(url), overrideOptions);
            return load(loader, parsedURL, resolveOptions);
        }
        catch (final MalformedURLException e) {
            throw new ConfigException.Generic("Bad URL in config.url system property: '" + url + "': " + e.getMessage(), e);
        }
    }
    
    public static Config load() {
        return load(ConfigParseOptions.defaults());
    }
    
    public static Config load(final ConfigParseOptions parseOptions) {
        return load(parseOptions, ConfigResolveOptions.defaults());
    }
    
    public static Config load(final ClassLoader loader) {
        return load(ConfigParseOptions.defaults().setClassLoader(loader));
    }
    
    public static Config load(final ClassLoader loader, final ConfigParseOptions parseOptions) {
        return load(parseOptions.setClassLoader(loader));
    }
    
    public static Config load(final ClassLoader loader, final ConfigResolveOptions resolveOptions) {
        return load(loader, ConfigParseOptions.defaults(), resolveOptions);
    }
    
    public static Config load(final ClassLoader loader, final ConfigParseOptions parseOptions, final ConfigResolveOptions resolveOptions) {
        return load(parseOptions.setClassLoader(loader), resolveOptions);
    }
    
    private static Config load(final ConfigParseOptions parseOptions, final ConfigResolveOptions resolveOptions) {
        final ConfigParseOptions withLoader = ensureClassLoader(parseOptions, "load");
        return ConfigImpl.computeCachedConfig(withLoader.getClassLoader(), "load", new Callable<Config>() {
            @Override
            public Config call() {
                return loadDefaultConfig(withLoader, resolveOptions);
            }
        });
    }
    
    public static Config defaultReference() {
        return defaultReference(checkedContextClassLoader("defaultReference"));
    }
    
    public static Config defaultReference(final ClassLoader loader) {
        return ConfigImpl.defaultReference(loader);
    }
    
    public static Config defaultOverrides() {
        return systemProperties();
    }
    
    public static Config defaultOverrides(final ClassLoader loader) {
        return systemProperties();
    }
    
    public static void invalidateCaches() {
        ConfigImpl.reloadSystemPropertiesConfig();
    }
    
    public static Config empty() {
        return empty(null);
    }
    
    public static Config empty(final String originDescription) {
        return ConfigImpl.emptyConfig(originDescription);
    }
    
    public static Config systemProperties() {
        return ConfigImpl.systemPropertiesAsConfig();
    }
    
    public static Config systemEnvironment() {
        return ConfigImpl.envVariablesAsConfig();
    }
    
    public static Config parseProperties(final Properties properties, final ConfigParseOptions options) {
        return Parseable.newProperties(properties, options).parse().toConfig();
    }
    
    public static Config parseProperties(final Properties properties) {
        return parseProperties(properties, ConfigParseOptions.defaults());
    }
    
    public static Config parseReader(final Reader reader, final ConfigParseOptions options) {
        return Parseable.newReader(reader, options).parse().toConfig();
    }
    
    public static Config parseReader(final Reader reader) {
        return parseReader(reader, ConfigParseOptions.defaults());
    }
    
    public static Config parseURL(final URL url, final ConfigParseOptions options) {
        return Parseable.newURL(url, options).parse().toConfig();
    }
    
    public static Config parseURL(final URL url) {
        return parseURL(url, ConfigParseOptions.defaults());
    }
    
    public static Config parseFile(final File file, final ConfigParseOptions options) {
        return Parseable.newFile(file, options).parse().toConfig();
    }
    
    public static Config parseFile(final File file) {
        return parseFile(file, ConfigParseOptions.defaults());
    }
    
    public static Config parseFileAnySyntax(final File fileBasename, final ConfigParseOptions options) {
        return ConfigImpl.parseFileAnySyntax(fileBasename, options).toConfig();
    }
    
    public static Config parseFileAnySyntax(final File fileBasename) {
        return parseFileAnySyntax(fileBasename, ConfigParseOptions.defaults());
    }
    
    public static Config parseResources(final Class<?> klass, final String resource, final ConfigParseOptions options) {
        return Parseable.newResources(klass, resource, options).parse().toConfig();
    }
    
    public static Config parseResources(final Class<?> klass, final String resource) {
        return parseResources(klass, resource, ConfigParseOptions.defaults());
    }
    
    public static Config parseResourcesAnySyntax(final Class<?> klass, final String resourceBasename, final ConfigParseOptions options) {
        return ConfigImpl.parseResourcesAnySyntax(klass, resourceBasename, options).toConfig();
    }
    
    public static Config parseResourcesAnySyntax(final Class<?> klass, final String resourceBasename) {
        return parseResourcesAnySyntax(klass, resourceBasename, ConfigParseOptions.defaults());
    }
    
    public static Config parseResources(final ClassLoader loader, final String resource, final ConfigParseOptions options) {
        return parseResources(resource, options.setClassLoader(loader));
    }
    
    public static Config parseResources(final ClassLoader loader, final String resource) {
        return parseResources(loader, resource, ConfigParseOptions.defaults());
    }
    
    public static Config parseResourcesAnySyntax(final ClassLoader loader, final String resourceBasename, final ConfigParseOptions options) {
        return ConfigImpl.parseResourcesAnySyntax(resourceBasename, options.setClassLoader(loader)).toConfig();
    }
    
    public static Config parseResourcesAnySyntax(final ClassLoader loader, final String resourceBasename) {
        return parseResourcesAnySyntax(loader, resourceBasename, ConfigParseOptions.defaults());
    }
    
    public static Config parseResources(final String resource, final ConfigParseOptions options) {
        final ConfigParseOptions withLoader = ensureClassLoader(options, "parseResources");
        return Parseable.newResources(resource, withLoader).parse().toConfig();
    }
    
    public static Config parseResources(final String resource) {
        return parseResources(resource, ConfigParseOptions.defaults());
    }
    
    public static Config parseResourcesAnySyntax(final String resourceBasename, final ConfigParseOptions options) {
        return ConfigImpl.parseResourcesAnySyntax(resourceBasename, options).toConfig();
    }
    
    public static Config parseResourcesAnySyntax(final String resourceBasename) {
        return parseResourcesAnySyntax(resourceBasename, ConfigParseOptions.defaults());
    }
    
    public static Config parseString(final String s, final ConfigParseOptions options) {
        return Parseable.newString(s, options).parse().toConfig();
    }
    
    public static Config parseString(final String s) {
        return parseString(s, ConfigParseOptions.defaults());
    }
    
    public static Config parseMap(final Map<String, ?> values, final String originDescription) {
        return ConfigImpl.fromPathMap(values, originDescription).toConfig();
    }
    
    public static Config parseMap(final Map<String, ?> values) {
        return parseMap(values, null);
    }
}
