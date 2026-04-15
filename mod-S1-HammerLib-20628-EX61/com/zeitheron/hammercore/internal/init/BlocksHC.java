// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.init;

import com.zeitheron.hammercore.api.inconnect.EnumConnTexVersion;
import com.zeitheron.hammercore.annotations.RegisterIf;
import com.zeitheron.hammercore.internal.blocks.BlockBorderedCobblestone;
import com.zeitheron.hammercore.internal.blocks.multipart.BlockMultipart;
import com.zeitheron.hammercore.internal.blocks.BlockLyingItem;

public class BlocksHC
{
    public static final BlockLyingItem LYING_ITEM;
    public static final BlockMultipart MULTIPART;
    @RegisterIf("com.zeitheron.hammercore.cfg.HammerCoreConfigs.hc_registerConnectedBlocks")
    public static final BlockBorderedCobblestone IRON_BORDERED_COBBLESTONE;
    @RegisterIf("com.zeitheron.hammercore.cfg.HammerCoreConfigs.hc_registerConnectedBlocks")
    public static final BlockBorderedCobblestone GOLD_BORDERED_COBBLESTONE;
    @RegisterIf("com.zeitheron.hammercore.cfg.HammerCoreConfigs.hc_registerConnectedBlocks")
    public static final BlockBorderedCobblestone DIAMOND_BORDERED_COBBLESTONE;
    @RegisterIf("com.zeitheron.hammercore.cfg.HammerCoreConfigs.hc_registerConnectedBlocks")
    public static final BlockBorderedCobblestone EMERALD_BORDERED_COBBLESTONE;
    @RegisterIf("com.zeitheron.hammercore.cfg.HammerCoreConfigs.hc_registerConnectedBlocks")
    public static final BlockBorderedCobblestone QUARTZ_BORDERED_COBBLESTONE;
    
    static {
        LYING_ITEM = new BlockLyingItem();
        MULTIPART = new BlockMultipart();
        IRON_BORDERED_COBBLESTONE = new BlockBorderedCobblestone("iron");
        GOLD_BORDERED_COBBLESTONE = new BlockBorderedCobblestone("gold");
        DIAMOND_BORDERED_COBBLESTONE = new BlockBorderedCobblestone("diamond", EnumConnTexVersion.V2);
        EMERALD_BORDERED_COBBLESTONE = new BlockBorderedCobblestone("emerald", EnumConnTexVersion.V2);
        QUARTZ_BORDERED_COBBLESTONE = new BlockBorderedCobblestone("quartz", EnumConnTexVersion.V3);
    }
}
