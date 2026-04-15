// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.config.MatchBlock;
import net.optifine.config.ConnectedParser;
import net.optifine.util.PropertiesOrdered;
import java.util.List;
import java.util.Properties;
import net.optifine.shaders.BlockAliases;
import net.optifine.util.ResUtils;
import java.util.ArrayList;

public class CustomBlockLayers
{
    private static amm[] renderLayers;
    public static boolean active;
    
    public static amm getRenderLayer(final awt blockState) {
        if (CustomBlockLayers.renderLayers == null) {
            return null;
        }
        if (blockState.p()) {
            return null;
        }
        if (!(blockState instanceof awp)) {
            return null;
        }
        final awp bsb = (awp)blockState;
        final int id = bsb.getBlockId();
        if (id <= 0 || id >= CustomBlockLayers.renderLayers.length) {
            return null;
        }
        return CustomBlockLayers.renderLayers[id];
    }
    
    public static void update() {
        CustomBlockLayers.renderLayers = null;
        CustomBlockLayers.active = false;
        final List<amm> list = new ArrayList<amm>();
        final String pathProps = "optifine/block.properties";
        final Properties props = ResUtils.readProperties(pathProps, "CustomBlockLayers");
        if (props != null) {
            readLayers(pathProps, props, list);
        }
        if (Config.isShaders()) {
            final PropertiesOrdered propsShaders = BlockAliases.getBlockLayerPropertes();
            if (propsShaders != null) {
                final String pathPropsShaders = "shaders/block.properties";
                readLayers(pathPropsShaders, propsShaders, list);
            }
        }
        if (list.isEmpty()) {
            return;
        }
        CustomBlockLayers.renderLayers = list.toArray(new amm[list.size()]);
        CustomBlockLayers.active = true;
    }
    
    private static void readLayers(final String pathProps, final Properties props, final List<amm> list) {
        Config.dbg("CustomBlockLayers: " + pathProps);
        readLayer("solid", amm.a, props, list);
        readLayer("cutout", amm.c, props, list);
        readLayer("cutout_mipped", amm.b, props, list);
        readLayer("translucent", amm.d, props, list);
    }
    
    private static void readLayer(final String name, final amm layer, final Properties props, final List<amm> listLayers) {
        final String key = "layer." + name;
        final String val = props.getProperty(key);
        if (val == null) {
            return;
        }
        final ConnectedParser cp = new ConnectedParser("CustomBlockLayers");
        final MatchBlock[] mbs = cp.parseMatchBlocks(val);
        if (mbs == null) {
            return;
        }
        for (int i = 0; i < mbs.length; ++i) {
            final MatchBlock mb = mbs[i];
            final int blockId = mb.getBlockId();
            if (blockId > 0) {
                while (listLayers.size() < blockId + 1) {
                    listLayers.add(null);
                }
                if (listLayers.get(blockId) != null) {
                    Config.warn("CustomBlockLayers: Block layer is already set, block: " + blockId + ", layer: " + name);
                }
                listLayers.set(blockId, layer);
            }
        }
    }
    
    public static boolean isActive() {
        return CustomBlockLayers.active;
    }
    
    static {
        CustomBlockLayers.renderLayers = null;
        CustomBlockLayers.active = false;
    }
}
