// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.tiles;

import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import ic2.core.util.Util;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import ic2.core.ref.TeBlock;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumRarity;
import ic2.core.block.TileEntityBlock;
import ic2.core.block.ITeBlock;

public enum TEs implements ITeBlock
{
    molecular_transformer((Class<? extends TileEntityBlock>)TileEntityMolecularAssembler.class, 0, EnumRarity.RARE), 
    quantum_generator((Class<? extends TileEntityBlock>)TileEntityQuantumGenerator.class, 1, EnumRarity.EPIC), 
    advanced_solar_panel((Class<? extends TileEntityBlock>)TileEntityAdvancedSolar.class, 2), 
    hybrid_solar_panel((Class<? extends TileEntityBlock>)TileEntityHybridSolar.class, 3, EnumRarity.RARE), 
    ultimate_solar_panel((Class<? extends TileEntityBlock>)TileEntityUltimateHybridSolar.class, 4, EnumRarity.EPIC), 
    quantum_solar_panel((Class<? extends TileEntityBlock>)TileEntityQuantumSolar.class, 5, EnumRarity.EPIC);
    
    private final Class<? extends TileEntityBlock> teClass;
    private final int itemMeta;
    private final EnumRarity rarity;
    private TileEntityBlock dummyTe;
    private static final TEs[] VALUES;
    public static final ResourceLocation IDENTITY;
    
    private TEs(final Class<? extends TileEntityBlock> teClass, final int itemMeta) {
        this(teClass, itemMeta, EnumRarity.UNCOMMON);
    }
    
    private TEs(final Class<? extends TileEntityBlock> teClass, final int itemMeta, final EnumRarity rarity) {
        this.teClass = teClass;
        this.itemMeta = itemMeta;
        this.rarity = rarity;
        GameRegistry.registerTileEntity((Class)teClass, "advanced_solar_panels:" + this.getName());
    }
    
    public boolean hasItem() {
        return true;
    }
    
    public String getName() {
        return this.name();
    }
    
    public int getId() {
        return this.itemMeta;
    }
    
    public ResourceLocation getIdentifier() {
        return TEs.IDENTITY;
    }
    
    public Class<? extends TileEntityBlock> getTeClass() {
        return this.teClass;
    }
    
    public boolean hasActive() {
        return this == TEs.quantum_generator;
    }
    
    public float getHardness() {
        return 3.0f;
    }
    
    public float getExplosionResistance() {
        return 15.0f;
    }
    
    public TeBlock.HarvestTool getHarvestTool() {
        return TeBlock.HarvestTool.Pickaxe;
    }
    
    public TeBlock.DefaultDrop getDefaultDrop() {
        return TeBlock.DefaultDrop.Self;
    }
    
    public boolean allowWrenchRotating() {
        return false;
    }
    
    public Set<EnumFacing> getSupportedFacings() {
        return Util.horizontalFacings;
    }
    
    public EnumRarity getRarity() {
        return this.rarity;
    }
    
    public static void buildDummies() {
        final ModContainer mc = Loader.instance().activeModContainer();
        if (mc == null || !"advanced_solar_panels".equals(mc.getModId())) {
            throw new IllegalAccessError("Don't mess with this please.");
        }
        for (final TEs block : TEs.VALUES) {
            if (block.teClass != null) {
                try {
                    block.dummyTe = (TileEntityBlock)block.teClass.newInstance();
                }
                catch (final Exception e) {
                    if (Util.inDev()) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    public TileEntityBlock getDummyTe() {
        return this.dummyTe;
    }
    
    static {
        VALUES = values();
        IDENTITY = new ResourceLocation("advanced_solar_panels", "machines");
    }
}
