// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.blocks.chest;

import net.minecraft.init.Blocks;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityDirtChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityObsidianChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityCrystalChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntitySilverChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityCopperChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityDiamondChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityGoldChest;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.item.ItemStack;
import cpw.mods.ironchest.common.gui.chest.slot.ValidatingChestSlot;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IStringSerializable;

public enum IronChestType implements IStringSerializable
{
    IRON(54, 9, true, "iron_chest.png", (Class<? extends TileEntityIronChest>)TileEntityIronChest.class, 184, 202), 
    GOLD(81, 9, true, "gold_chest.png", (Class<? extends TileEntityIronChest>)TileEntityGoldChest.class, 184, 256), 
    DIAMOND(108, 12, true, "diamond_chest.png", (Class<? extends TileEntityIronChest>)TileEntityDiamondChest.class, 184, 256), 
    COPPER(45, 9, false, "copper_chest.png", (Class<? extends TileEntityIronChest>)TileEntityCopperChest.class, 184, 184), 
    SILVER(72, 9, false, "silver_chest.png", (Class<? extends TileEntityIronChest>)TileEntitySilverChest.class, 184, 238), 
    CRYSTAL(108, 12, true, "crystal_chest.png", (Class<? extends TileEntityIronChest>)TileEntityCrystalChest.class, 238, 256), 
    OBSIDIAN(108, 12, false, "obsidian_chest.png", (Class<? extends TileEntityIronChest>)TileEntityObsidianChest.class, 238, 256), 
    DIRTCHEST9000(1, 1, false, "dirt_chest.png", (Class<? extends TileEntityIronChest>)TileEntityDirtChest.class, 184, 184), 
    WOOD(0, 0, false, "", (Class<? extends TileEntityIronChest>)null, 0, 0);
    
    public static final IronChestType[] VALUES;
    public final String name;
    public final int size;
    public final int rowLength;
    public final boolean tieredChest;
    public final ResourceLocation modelTexture;
    private String breakTexture;
    public final Class<? extends TileEntityIronChest> clazz;
    public final int xSize;
    public final int ySize;
    private static final Item DIRT_ITEM;
    
    private IronChestType(final int size, final int rowLength, final boolean tieredChest, final String modelTexture, final Class<? extends TileEntityIronChest> clazz, final int xSize, final int ySize) {
        this.name = this.name().toLowerCase();
        this.size = size;
        this.rowLength = rowLength;
        this.tieredChest = tieredChest;
        this.modelTexture = new ResourceLocation("ironchest", "textures/model/chest/" + modelTexture);
        this.clazz = clazz;
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    public String getBreakTexture() {
        if (this.breakTexture == null) {
            switch (this) {
                case DIRTCHEST9000: {
                    this.breakTexture = "minecraft:blocks/dirt";
                    break;
                }
                case OBSIDIAN: {
                    this.breakTexture = "minecraft:blocks/obsidian";
                    break;
                }
                case WOOD: {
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
    
    public String func_176610_l() {
        return this.name;
    }
    
    public int getRowCount() {
        return this.size / this.rowLength;
    }
    
    public boolean isTransparent() {
        return this == IronChestType.CRYSTAL;
    }
    
    public boolean isValidForCreativeMode() {
        return this != IronChestType.WOOD;
    }
    
    public boolean isExplosionResistant() {
        return this == IronChestType.OBSIDIAN;
    }
    
    public Slot makeSlot(final IInventory chestInventory, final int index, final int x, final int y) {
        return new ValidatingChestSlot(chestInventory, index, x, y, this);
    }
    
    public boolean acceptsStack(final ItemStack itemstack) {
        return this != IronChestType.DIRTCHEST9000 || itemstack.func_190926_b() || itemstack.func_77973_b() == IronChestType.DIRT_ITEM;
    }
    
    public void adornItemDrop(final ItemStack item) {
        if (this == IronChestType.DIRTCHEST9000) {
            item.func_77983_a("dirtchest", (NBTBase)new NBTTagByte((byte)1));
        }
    }
    
    public TileEntityIronChest makeEntity() {
        switch (this) {
            case IRON: {
                return new TileEntityIronChest();
            }
            case GOLD: {
                return new TileEntityGoldChest();
            }
            case DIAMOND: {
                return new TileEntityDiamondChest();
            }
            case COPPER: {
                return new TileEntityCopperChest();
            }
            case SILVER: {
                return new TileEntitySilverChest();
            }
            case CRYSTAL: {
                return new TileEntityCrystalChest();
            }
            case OBSIDIAN: {
                return new TileEntityObsidianChest();
            }
            case DIRTCHEST9000: {
                return new TileEntityDirtChest();
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        VALUES = values();
        DIRT_ITEM = Item.func_150898_a(Blocks.field_150346_d);
    }
}
