// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.hocon;

import java.util.concurrent.Callable;
import slimeknights.mantle.configurate.loader.HeaderMode;
import slimeknights.mantle.typesafe.config.ConfigOriginFactory;
import slimeknights.mantle.configurate.commented.SimpleCommentedConfigurationNode;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import slimeknights.mantle.configurate.ConfigurationOptions;
import java.lang.reflect.InvocationTargetException;
import slimeknights.mantle.typesafe.config.ConfigValueFactory;
import java.util.ArrayList;
import java.io.Writer;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.List;
import slimeknights.mantle.typesafe.config.ConfigList;
import com.google.common.collect.ImmutableMap;
import slimeknights.mantle.typesafe.config.ConfigObject;
import com.google.common.base.Joiner;
import java.io.IOException;
import java.util.Iterator;
import slimeknights.mantle.typesafe.config.Config;
import java.util.Map;
import java.io.Reader;
import slimeknights.mantle.typesafe.config.ConfigFactory;
import java.io.BufferedReader;
import slimeknights.mantle.configurate.loader.CommentHandlers;
import slimeknights.mantle.configurate.loader.CommentHandler;
import slimeknights.mantle.typesafe.config.ConfigValue;
import java.lang.reflect.Constructor;
import slimeknights.mantle.typesafe.config.ConfigOrigin;
import slimeknights.mantle.typesafe.config.ConfigParseOptions;
import slimeknights.mantle.typesafe.config.ConfigRenderOptions;
import java.util.regex.Pattern;
import slimeknights.mantle.configurate.commented.CommentedConfigurationNode;
import slimeknights.mantle.configurate.loader.AbstractConfigurationLoader;

public class HoconConfigurationLoader extends AbstractConfigurationLoader<CommentedConfigurationNode>
{
    public static final Pattern CRLF_MATCH;
    private final ConfigRenderOptions render;
    private final ConfigParseOptions parse;
    private static final ConfigOrigin CONFIGURATE_ORIGIN;
    private static final Constructor<? extends ConfigValue> CONFIG_OBJECT_CONSTRUCTOR;
    private static final Constructor<? extends ConfigValue> CONFIG_LIST_CONSTRUCTOR;
    
    public static Builder builder() {
        return new Builder();
    }
    
    private HoconConfigurationLoader(final Builder build) {
        super(build, new CommentHandler[] { CommentHandlers.HASH, CommentHandlers.DOUBLE_SLASH });
        this.render = build.getRenderOptions();
        this.parse = build.getParseOptions();
    }
    
    public void loadInternal(final CommentedConfigurationNode node, final BufferedReader reader) throws IOException {
        Config hoconConfig = ConfigFactory.parseReader(reader, this.parse);
        hoconConfig = hoconConfig.resolve();
        for (final Map.Entry<String, ConfigValue> ent : hoconConfig.root().entrySet()) {
            this.readConfigValue(ent.getValue(), node.getNode(new Object[] { ent.getKey() }));
        }
    }
    
    private void readConfigValue(final ConfigValue value, final CommentedConfigurationNode node) {
        if (!value.origin().comments().isEmpty()) {
            node.setComment(HoconConfigurationLoader.CRLF_MATCH.matcher(Joiner.on('\n').join((Iterable)value.origin().comments())).replaceAll(""));
        }
        switch (value.valueType()) {
            case OBJECT: {
                if (((ConfigObject)value).isEmpty()) {
                    node.setValue((Object)ImmutableMap.of());
                    break;
                }
                for (final Map.Entry<String, ConfigValue> ent : ((ConfigObject)value).entrySet()) {
                    this.readConfigValue(ent.getValue(), node.getNode(new Object[] { ent.getKey() }));
                }
                break;
            }
            case LIST: {
                final List<ConfigValue> values = (ConfigList)value;
                for (int i = 0; i < values.size(); ++i) {
                    this.readConfigValue(values.get(i), node.getNode(new Object[] { i }));
                }
                break;
            }
            case NULL: {
                return;
            }
            default: {
                node.setValue(value.unwrapped());
                break;
            }
        }
    }
    
    @Override
    protected void saveInternal(final ConfigurationNode node, final Writer writer) throws IOException {
        if (node.hasMapChildren()) {
            final ConfigValue value = this.fromValue(node);
            final String renderedValue = value.render(this.render);
            writer.write(renderedValue);
            return;
        }
        if (node.getValue() == null) {
            writer.write(HoconConfigurationLoader.SYSTEM_LINE_SEPARATOR);
            return;
        }
        throw new IOException("HOCON cannot write nodes not in map format!");
    }
    
    private ConfigValue fromValue(final ConfigurationNode node) {
        ConfigValue ret;
        if (node.hasMapChildren()) {
            final Map<String, ConfigValue> children = (Map<String, ConfigValue>)node.getOptions().getMapFactory().create();
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                children.put(String.valueOf(ent.getKey()), this.fromValue((ConfigurationNode)ent.getValue()));
            }
            ret = this.newConfigObject(children);
        }
        else if (node.hasListChildren()) {
            final List<ConfigValue> children2 = new ArrayList<ConfigValue>();
            for (final ConfigurationNode ent2 : node.getChildrenList()) {
                children2.add(this.fromValue(ent2));
            }
            ret = this.newConfigList(children2);
        }
        else {
            ret = ConfigValueFactory.fromAnyRef(node.getValue(), "configurate-hocon");
        }
        if (node instanceof CommentedConfigurationNode) {
            final CommentedConfigurationNode commentedNode = (CommentedConfigurationNode)node;
            final ConfigValue finalRet = ret;
            ret = commentedNode.getComment().map(comment -> finalRet.withOrigin(finalRet.origin().withComments(HoconConfigurationLoader.LINE_SPLITTER.splitToList((CharSequence)comment)))).orElse(ret);
        }
        return ret;
    }
    
    ConfigValue newConfigObject(final Map<String, ConfigValue> vals) {
        try {
            return (ConfigValue)HoconConfigurationLoader.CONFIG_OBJECT_CONSTRUCTOR.newInstance(HoconConfigurationLoader.CONFIGURATE_ORIGIN, vals);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    ConfigValue newConfigList(final List<ConfigValue> vals) {
        try {
            return (ConfigValue)HoconConfigurationLoader.CONFIG_LIST_CONSTRUCTOR.newInstance(HoconConfigurationLoader.CONFIGURATE_ORIGIN, vals);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public CommentedConfigurationNode createEmptyNode(ConfigurationOptions options) {
        options = options.setAcceptedTypes((Set<Class<?>>)ImmutableSet.of((Object)Map.class, (Object)List.class, (Object)Double.class, (Object)Long.class, (Object)Integer.class, (Object)Boolean.class, (Object[])new Class[] { String.class, Number.class }));
        return SimpleCommentedConfigurationNode.root(options);
    }
    
    static {
        CRLF_MATCH = Pattern.compile("\r\n?");
        CONFIGURATE_ORIGIN = ConfigOriginFactory.newSimple("configurate-hocon");
        Class<? extends ConfigValue> objectClass;
        Class<? extends ConfigValue> listClass;
        try {
            objectClass = Class.forName("slimeknights.mantle.typesafe.config.impl.SimpleConfigObject").asSubclass(ConfigValue.class);
            listClass = Class.forName("slimeknights.mantle.typesafe.config.impl.SimpleConfigList").asSubclass(ConfigValue.class);
        }
        catch (final ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
        try {
            (CONFIG_OBJECT_CONSTRUCTOR = objectClass.getDeclaredConstructor(ConfigOrigin.class, Map.class)).setAccessible(true);
            (CONFIG_LIST_CONSTRUCTOR = listClass.getDeclaredConstructor(ConfigOrigin.class, List.class)).setAccessible(true);
        }
        catch (final NoSuchMethodException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }
    
    public static class Builder extends AbstractConfigurationLoader.Builder<Builder>
    {
        private ConfigRenderOptions render;
        private ConfigParseOptions parse;
        
        protected Builder() {
            this.render = ConfigRenderOptions.defaults().setOriginComments(false).setJson(false);
            this.parse = ConfigParseOptions.defaults();
        }
        
        public ConfigRenderOptions getRenderOptions() {
            return this.render;
        }
        
        public ConfigParseOptions getParseOptions() {
            return this.parse;
        }
        
        public Builder setRenderOptions(final ConfigRenderOptions options) {
            this.render = options;
            return this;
        }
        
        public Builder setParseOptions(final ConfigParseOptions options) {
            this.parse = options;
            return this;
        }
        
        @Override
        public HoconConfigurationLoader build() {
            return new HoconConfigurationLoader(this, null);
        }
    }
}
