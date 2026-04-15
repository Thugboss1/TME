// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import net.optifine.config.MatchBlock;
import java.util.Iterator;
import java.util.Set;
import java.util.Properties;
import net.optifine.util.StrUtils;
import net.optifine.config.ConnectedParser;
import net.optifine.shaders.config.MacroProcessor;
import java.io.IOException;
import net.optifine.reflect.ReflectorForge;
import java.io.InputStream;
import java.util.List;
import java.util.ArrayList;
import net.optifine.reflect.Reflector;
import net.optifine.util.PropertiesOrdered;

public class BlockAliases
{
    private static BlockAlias[][] blockAliases;
    private static PropertiesOrdered blockLayerPropertes;
    private static boolean updateOnResourcesReloaded;
    
    public static int getBlockAliasId(final int blockId, final int metadata) {
        if (BlockAliases.blockAliases == null) {
            return blockId;
        }
        if (blockId < 0 || blockId >= BlockAliases.blockAliases.length) {
            return blockId;
        }
        final BlockAlias[] aliases = BlockAliases.blockAliases[blockId];
        if (aliases == null) {
            return blockId;
        }
        for (int i = 0; i < aliases.length; ++i) {
            final BlockAlias ba = aliases[i];
            if (ba.matches(blockId, metadata)) {
                return ba.getBlockAliasId();
            }
        }
        return blockId;
    }
    
    public static void resourcesReloaded() {
        if (!BlockAliases.updateOnResourcesReloaded) {
            return;
        }
        BlockAliases.updateOnResourcesReloaded = false;
        update(Shaders.getShaderPack());
    }
    
    public static void update(final IShaderPack shaderPack) {
        reset();
        if (shaderPack == null) {
            return;
        }
        if (Reflector.Loader_getActiveModList.exists() && bib.z().P() == null) {
            Config.dbg("[Shaders] Delayed loading of block mappings after resources are loaded");
            BlockAliases.updateOnResourcesReloaded = true;
            return;
        }
        final List<List<BlockAlias>> listBlockAliases = new ArrayList<List<BlockAlias>>();
        final String path = "/shaders/block.properties";
        final InputStream in = shaderPack.getResourceAsStream(path);
        if (in != null) {
            loadBlockAliases(in, path, listBlockAliases);
        }
        loadModBlockAliases(listBlockAliases);
        if (listBlockAliases.size() <= 0) {
            return;
        }
        BlockAliases.blockAliases = toArrays(listBlockAliases);
    }
    
    private static void loadModBlockAliases(final List<List<BlockAlias>> listBlockAliases) {
        final String[] modIds = ReflectorForge.getForgeModIds();
        for (int i = 0; i < modIds.length; ++i) {
            final String modId = modIds[i];
            try {
                final nf loc = new nf(modId, "shaders/block.properties");
                final InputStream in = Config.getResourceStream(loc);
                loadBlockAliases(in, loc.toString(), listBlockAliases);
            }
            catch (final IOException ex) {}
        }
    }
    
    private static void loadBlockAliases(InputStream in, final String path, final List<List<BlockAlias>> listBlockAliases) {
        if (in == null) {
            return;
        }
        try {
            in = MacroProcessor.process(in, path);
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            Config.dbg("[Shaders] Parsing block mappings: " + path);
            final ConnectedParser cp = new ConnectedParser("Shaders");
            final Set keys = props.keySet();
            for (final String key : keys) {
                final String val = props.getProperty(key);
                if (key.startsWith("layer.")) {
                    if (BlockAliases.blockLayerPropertes == null) {
                        BlockAliases.blockLayerPropertes = new PropertiesOrdered();
                    }
                    BlockAliases.blockLayerPropertes.put(key, val);
                }
                else {
                    final String prefix = "block.";
                    if (!key.startsWith(prefix)) {
                        Config.warn("[Shaders] Invalid block ID: " + key);
                    }
                    else {
                        final String blockIdStr = StrUtils.removePrefix(key, prefix);
                        final int blockId = Config.parseInt(blockIdStr, -1);
                        if (blockId < 0) {
                            Config.warn("[Shaders] Invalid block ID: " + key);
                        }
                        else {
                            final MatchBlock[] matchBlocks = cp.parseMatchBlocks(val);
                            if (matchBlocks == null || matchBlocks.length < 1) {
                                Config.warn("[Shaders] Invalid block ID mapping: " + key + "=" + val);
                            }
                            else {
                                final BlockAlias ba = new BlockAlias(blockId, matchBlocks);
                                addToList(listBlockAliases, ba);
                            }
                        }
                    }
                }
            }
        }
        catch (final IOException e) {
            Config.warn("[Shaders] Error reading: " + path);
        }
    }
    
    private static void addToList(final List<List<BlockAlias>> blocksAliases, final BlockAlias ba) {
        final int[] blockIds = ba.getMatchBlockIds();
        for (int i = 0; i < blockIds.length; ++i) {
            final int blockId = blockIds[i];
            while (blockId >= blocksAliases.size()) {
                blocksAliases.add(null);
            }
            List<BlockAlias> blockAliases = blocksAliases.get(blockId);
            if (blockAliases == null) {
                blockAliases = new ArrayList<BlockAlias>();
                blocksAliases.set(blockId, blockAliases);
            }
            final BlockAlias baBlock = new BlockAlias(ba.getBlockAliasId(), ba.getMatchBlocks(blockId));
            blockAliases.add(baBlock);
        }
    }
    
    private static BlockAlias[][] toArrays(final List<List<BlockAlias>> listBlocksAliases) {
        final BlockAlias[][] bas = new BlockAlias[listBlocksAliases.size()][];
        for (int i = 0; i < bas.length; ++i) {
            final List<BlockAlias> listBlockAliases = listBlocksAliases.get(i);
            if (listBlockAliases != null) {
                bas[i] = listBlockAliases.toArray(new BlockAlias[listBlockAliases.size()]);
            }
        }
        return bas;
    }
    
    public static PropertiesOrdered getBlockLayerPropertes() {
        return BlockAliases.blockLayerPropertes;
    }
    
    public static void reset() {
        BlockAliases.blockAliases = null;
        BlockAliases.blockLayerPropertes = null;
    }
    
    static {
        BlockAliases.blockAliases = null;
        BlockAliases.blockLayerPropertes = null;
    }
}
