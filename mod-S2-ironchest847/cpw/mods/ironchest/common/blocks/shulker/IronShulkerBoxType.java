// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.blocks.shulker;

import cpw.mods.ironchest.common.tileentity.shulker.TileEntityObsidianShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityCrystalShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntitySilverShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityCopperShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityDiamondShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityGoldShulkerBox;
import net.minecraft.item.EnumDyeColor;
import cpw.mods.ironchest.common.gui.shulker.slot.ValidatingShulkerBoxSlot;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.util.IStringSerializable;

public enum IronShulkerBoxType implements IStringSerializable
{
    IRON(54, 9, true, "_iron.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityIronShulkerBox.class, 184, 202), 
    GOLD(81, 9, true, "_gold.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityGoldShulkerBox.class, 184, 256), 
    DIAMOND(108, 12, true, "_diamond.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityDiamondShulkerBox.class, 184, 256), 
    COPPER(45, 9, false, "_copper.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityCopperShulkerBox.class, 184, 184), 
    SILVER(72, 9, false, "_silver.png", (Class<? extends TileEntityIronShulkerBox>)TileEntitySilverShulkerBox.class, 184, 238), 
    CRYSTAL(108, 12, true, "_crystal.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityCrystalShulkerBox.class, 238, 256), 
    OBSIDIAN(108, 12, false, "_obsidian.png", (Class<? extends TileEntityIronShulkerBox>)TileEntityObsidianShulkerBox.class, 238, 256), 
    VANILLA(0, 0, false, "", (Class<? extends TileEntityIronShulkerBox>)null, 0, 0);
    
    public static final IronShulkerBoxType[] VALUES;
    public final String name;
    public final int size;
    public final int rowLength;
    public final boolean tieredShulkerBox;
    public final String modelTexture;
    public final Class<? extends TileEntityIronShulkerBox> clazz;
    public final int xSize;
    public final int ySize;
    private String breakTexture;
    
    private IronShulkerBoxType(final int size, final int rowLength, final boolean tieredShulkerBox, final String modelTexture, final Class<? extends TileEntityIronShulkerBox> clazz, final int xSize, final int ySize) {
        this.name = this.name().toLowerCase();
        this.size = size;
        this.rowLength = rowLength;
        this.tieredShulkerBox = tieredShulkerBox;
        this.modelTexture = modelTexture;
        this.clazz = clazz;
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public String getBreakTexture() {
        if (this.breakTexture == null) {
            switch (this) {
                case OBSIDIAN: {
                    this.breakTexture = "minecraft:blocks/obsidian";
                    break;
                }
                case VANILLA: {
                    this.breakTexture = "minecraft:blocks/planks_oak";
                    break;
                }
                default: {
                    this.breakTexture = "ironchest:blocks/" + this.func_176610_l() + "break";
                    break;
                }
            }
        }
        return this.breakTexture;
    }
    
    public int getRowCount() {
        return this.size / this.rowLength;
    }
    
    public boolean isTransparent() {
        return this == IronShulkerBoxType.CRYSTAL;
    }
    
    public boolean isValidForCreativeMode() {
        return this != IronShulkerBoxType.VANILLA;
    }
    
    public boolean isExplosionResistant() {
        return this == IronShulkerBoxType.OBSIDIAN;
    }
    
    public Slot makeSlot(final IInventory chestInventory, final int index, final int x, final int y) {
        return new ValidatingShulkerBoxSlot(chestInventory, index, x, y);
    }
    
    public TileEntityIronShulkerBox makeEntity(final EnumDyeColor colorIn) {
        switch (this) {
            case IRON: {
                return new TileEntityIronShulkerBox(colorIn);
            }
            case GOLD: {
                return new TileEntityGoldShulkerBox(colorIn);
            }
            case DIAMOND: {
                return new TileEntityDiamondShulkerBox(colorIn);
            }
            case COPPER: {
                return new TileEntityCopperShulkerBox(colorIn);
            }
            case SILVER: {
                return new TileEntitySilverShulkerBox(colorIn);
            }
            case CRYSTAL: {
                return new TileEntityCrystalShulkerBox(colorIn);
            }
            case OBSIDIAN: {
                return new TileEntityObsidianShulkerBox(colorIn);
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        VALUES = values();
    }
}
