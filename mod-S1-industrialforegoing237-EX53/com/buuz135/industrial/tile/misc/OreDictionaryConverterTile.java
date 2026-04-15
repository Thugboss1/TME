// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.proxy.client.infopiece.OreDictionaryInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.function.Predicate;
import java.util.Arrays;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class OreDictionaryConverterTile extends CustomSidedTileEntity
{
    public static final String[] ACCEPTED_ENTRIES;
    private static final String MOD_ID = "ModId";
    private static final String ORE_DICT = "OreDict";
    private ItemStackHandler filter;
    private ItemStackHandler change;
    private String modid;
    private String oreDict;
    
    public OreDictionaryConverterTile() {
        super(OreDictionaryConverterTile.class.getName().hashCode());
        this.modid = "";
        this.oreDict = "";
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.filter = new ItemStackHandler(1) {
            public int getSlotLimit(final int slot) {
                return 1;
            }
            
            protected void onContentsChanged(final int slot) {
                if (!OreDictionaryConverterTile.this.field_145850_b.field_72995_K) {
                    for (int i = 0; i < OreDictionaryConverterTile.this.change.getSlots(); ++i) {
                        final ItemStack stack = OreDictionaryConverterTile.this.change.getStackInSlot(i).func_77946_l();
                        if (!stack.func_190926_b()) {
                            final float f = 0.7f;
                            final float d0 = OreDictionaryConverterTile.this.field_145850_b.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
                            final float d2 = OreDictionaryConverterTile.this.field_145850_b.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
                            final float d3 = OreDictionaryConverterTile.this.field_145850_b.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5f;
                            final EntityItem entityitem = new EntityItem(OreDictionaryConverterTile.this.field_145850_b, (double)(OreDictionaryConverterTile.this.field_174879_c.func_177958_n() + d0), (double)(OreDictionaryConverterTile.this.field_174879_c.func_177956_o() + d2 + 1.0f), (double)(OreDictionaryConverterTile.this.field_174879_c.func_177952_p() + d3), stack);
                            entityitem.func_174869_p();
                            if (stack.func_77942_o()) {
                                entityitem.func_92059_d().func_77982_d(stack.func_77978_p().func_74737_b());
                            }
                            OreDictionaryConverterTile.this.field_145850_b.func_72838_d((Entity)entityitem);
                        }
                        OreDictionaryConverterTile.this.change.getStackInSlot(i).func_190920_e(0);
                    }
                    if (!this.getStackInSlot(0).func_190926_b()) {
                        final List<String> dicts = ItemStackUtils.getOreDictionaryEntries(this.getStackInSlot(0));
                        if (dicts.size() > 0) {
                            OreDictionaryConverterTile.this.modid = this.getStackInSlot(0).func_77973_b().getRegistryName().func_110624_b();
                            OreDictionaryConverterTile.this.oreDict = dicts.get(0);
                        }
                    }
                    OreDictionaryConverterTile.access$1200(OreDictionaryConverterTile.this);
                }
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.filter, EnumDyeColor.BLUE, "filter", 18, 25, 1, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return ItemStackUtils.getOreDictionaryEntries(stack).stream().anyMatch(s -> Arrays.stream(OreDictionaryConverterTile.ACCEPTED_ENTRIES).anyMatch(s::startsWith));
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.filter, "filter");
        this.change = new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                super.onContentsChanged(slot);
                if (!this.getStackInSlot(slot).func_190926_b() && !OreDictionaryConverterTile.this.filter.getStackInSlot(0).func_77969_a(this.getStackInSlot(slot))) {
                    final int size = this.getStackInSlot(slot).func_190916_E();
                    this.setStackInSlot(slot, ItemStack.field_190927_a);
                    final ItemStack stack = OreDictionaryConverterTile.this.filter.getStackInSlot(0).func_77946_l();
                    stack.func_190920_e(size);
                    ItemHandlerHelper.insertItem((IItemHandler)OreDictionaryConverterTile.this.change, stack, false);
                    OreDictionaryConverterTile.access$1400(OreDictionaryConverterTile.this);
                }
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.change, EnumDyeColor.ORANGE, "change", 18, 61, 9, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return !OreDictionaryConverterTile.this.filter.getStackInSlot(0).func_190926_b() && !OreDictionaryConverterTile.this.filter.getStackInSlot(0).func_77969_a(stack) && ItemStackUtils.getOreDictionaryEntries(stack).contains(OreDictionaryConverterTile.this.oreDict);
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.registerSyncStringPart("ModId", nbtTagString -> this.modid = nbtTagString.func_150285_a_(), () -> new NBTTagString(this.modid), SyncProviderLevel.GUI);
        this.registerSyncStringPart("OreDict", nbtTagString -> this.oreDict = nbtTagString.func_150285_a_(), () -> new NBTTagString(this.oreDict), SyncProviderLevel.GUI);
    }
    
    protected void innerUpdate() {
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        this.modid = compound.func_74779_i("ModId");
        this.oreDict = compound.func_74779_i("OreDict");
        super.func_145839_a(compound);
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound compound2 = super.func_189515_b(compound);
        compound2.func_74778_a("ModId", this.modid);
        compound2.func_74778_a("OreDict", this.oreDict);
        return compound2;
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer)container);
        pieces.add((IGuiContainerPiece)new OreDictionaryInfoPiece(this, 42, 21));
        return pieces;
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    protected boolean getShowRedstoneControlPiece() {
        return false;
    }
    
    public ItemStackHandler getFilter() {
        return this.filter;
    }
    
    public String getModid() {
        return this.modid;
    }
    
    public String getOreDict() {
        return this.oreDict;
    }
    
    static /* synthetic */ void access$1200(final OreDictionaryConverterTile x0) {
        x0.forceSync();
    }
    
    static /* synthetic */ void access$1400(final OreDictionaryConverterTile x0) {
        x0.forceSync();
    }
    
    static {
        ACCEPTED_ENTRIES = new String[] { "ore", "ingot", "nugget", "gem", "dust", "block", "gear", "plate" };
    }
}
