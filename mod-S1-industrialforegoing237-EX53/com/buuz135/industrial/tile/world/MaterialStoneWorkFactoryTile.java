// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import net.minecraft.init.Items;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.ndrei.teslacorelib.TeslaCoreLib;
import java.util.Arrays;
import java.util.ListIterator;
import com.buuz135.industrial.utils.CraftingUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.init.Blocks;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import net.minecraft.nbt.NBTTagCompound;
import com.buuz135.industrial.proxy.client.infopiece.MaterialStoneWorkInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import java.util.LinkedHashMap;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class MaterialStoneWorkFactoryTile extends CustomElectricMachine
{
    private static final String NBT_MODE = "Mode";
    private LinkedHashMap<ItemStackHandler, Mode> modeList;
    
    public MaterialStoneWorkFactoryTile() {
        super(MaterialStoneWorkFactoryTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.modeList = new LinkedHashMap<ItemStackHandler, Mode>();
        final EnumDyeColor[] colors = { EnumDyeColor.YELLOW, EnumDyeColor.BLUE, EnumDyeColor.GREEN, EnumDyeColor.ORANGE, EnumDyeColor.PURPLE };
        for (int i = 0; i < 5; ++i) {
            final ItemStackHandler item = new ItemStackHandler(2);
            this.addInventory((IItemHandler)new CustomColoredItemHandler(item, colors[i], "Material process", 50 + 24 * i, 25, 1, 2) {
                public boolean canInsertItem(final int slot, final ItemStack stack) {
                    return false;
                }
            });
            this.addInventoryToStorage(item, "item" + i);
            this.modeList.put(item, Mode.NONE);
        }
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        for (int i = 0; i < this.modeList.size() - 1; ++i) {
            pieces.add((IGuiContainerPiece)new MaterialStoneWorkInfoPiece(this, 62 + 24 * i, 64, i));
        }
        return pieces;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound compound2 = super.func_189515_b(compound);
        final NBTTagCompound m = new NBTTagCompound();
        this.modeList.forEach((handler, mode) -> m.func_74778_a(String.valueOf(Iterators.indexOf((Iterator)this.modeList.entrySet().iterator(), input -> input.getKey().equals(handler))), mode.toString()));
        compound2.func_74782_a("Mode", (NBTBase)m);
        return compound2;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (compound.func_74764_b("Mode")) {
            compound.func_74775_l("Mode").func_150296_c().forEach(s -> {
                final Map.Entry it = (Map.Entry)Iterators.get((Iterator)this.modeList.entrySet().iterator(), Integer.parseInt(s));
                this.modeList.replace((ItemStackHandler)it.getKey(), Mode.valueOf(compound.func_74775_l("Mode").func_74779_i(s)));
            });
        }
    }
    
    protected float performWork() {
        final int i = 0;
        final ListIterator<Map.Entry<ItemStackHandler, Mode>> it = (ListIterator<Map.Entry<ItemStackHandler, Mode>>)ImmutableList.copyOf((Collection)this.modeList.entrySet()).reverse().listIterator();
        final int work = (int)Math.pow(2.0, this.speedUpgradeLevel());
        Map.Entry<ItemStackHandler, Mode> nextEntry = null;
        while (it.hasNext()) {
            final Map.Entry<ItemStackHandler, Mode> currentEntry = it.next();
            final ItemStack cobble = new ItemStack(Blocks.field_150347_e, work);
            if (nextEntry != null) {
                if (currentEntry.getValue() == Mode.FURNACE) {
                    for (int slot = 0; slot < currentEntry.getKey().getSlots(); ++slot) {
                        if (!currentEntry.getKey().getStackInSlot(slot).func_190926_b()) {
                            final ItemStack stack = currentEntry.getKey().getStackInSlot(slot).func_77946_l();
                            stack.func_190920_e(1);
                            final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(stack).func_77946_l();
                            result.func_190920_e(work);
                            if (!result.func_190926_b() && ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result, true).func_190926_b()) {
                                ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result, false);
                                currentEntry.getKey().getStackInSlot(slot).func_190918_g(work);
                                return 1.0f;
                            }
                        }
                    }
                }
                if (currentEntry.getValue() == Mode.CRAFT_BIG || currentEntry.getValue() == Mode.CRAFT_SMALL) {
                    final int size = (currentEntry.getValue() == Mode.CRAFT_BIG) ? 3 : 2;
                    for (int slot2 = 0; slot2 < currentEntry.getKey().getSlots(); ++slot2) {
                        if (currentEntry.getKey().getStackInSlot(slot2).func_190916_E() >= size * size) {
                            final ItemStack result = CraftingUtils.findOutput(size, currentEntry.getKey().getStackInSlot(slot2), this.field_145850_b);
                            if (!result.func_190926_b() && ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result, true).func_190926_b()) {
                                ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result, false);
                                currentEntry.getKey().getStackInSlot(slot2).func_190918_g(size * size);
                                return 1.0f;
                            }
                        }
                    }
                }
                if (currentEntry.getValue() == Mode.GRIND) {
                    for (int slot = 0; slot < currentEntry.getKey().getSlots(); ++slot) {
                        final ItemStack result2 = CraftingUtils.getCrushOutput(new ItemStack(currentEntry.getKey().getStackInSlot(slot).func_77973_b(), 1)).func_77946_l();
                        result2.func_190920_e(work);
                        if (!result2.func_190926_b() && ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result2, true).func_190926_b()) {
                            ItemHandlerHelper.insertItem((IItemHandler)nextEntry.getKey(), result2, false);
                            currentEntry.getKey().getStackInSlot(slot).func_190918_g(work);
                            return 1.0f;
                        }
                    }
                }
                if (!it.hasNext() && !cobble.equals(ItemHandlerHelper.insertItem((IItemHandler)currentEntry.getKey(), cobble, true))) {
                    ItemHandlerHelper.insertItem((IItemHandler)currentEntry.getKey(), cobble, false);
                    return 1.0f;
                }
            }
            nextEntry = currentEntry;
        }
        return (float)i;
    }
    
    protected boolean shouldAddFluidItemsInventory() {
        return false;
    }
    
    public void nextMode(final int id) {
        final Map.Entry<ItemStackHandler, Mode> it = this.getEntry(id);
        this.modeList.replace(it.getKey(), Mode.values()[(Arrays.asList(Mode.values()).indexOf(it.getValue()) + 1) % Mode.values().length]);
        if (TeslaCoreLib.INSTANCE.isClientSide()) {
            final NBTTagCompound compound = this.setupSpecialNBTMessage("CHANGE_MODE");
            final Map.Entry<ItemStackHandler, Mode> mode = this.getEntry(id);
            compound.func_74768_a("id", id);
            compound.func_74778_a("value", mode.getValue().toString());
            this.sendToServer(compound);
        }
    }
    
    protected SimpleNBTMessage processClientMessage(final String messageType, final NBTTagCompound compound) {
        super.processClientMessage(messageType, compound);
        if (messageType.equals("CHANGE_MODE")) {
            final Map.Entry<ItemStackHandler, Mode> entry = this.getEntry(compound.func_74762_e("id"));
            this.modeList.replace(entry.getKey(), Mode.valueOf(compound.func_74779_i("value")));
        }
        return null;
    }
    
    public Map.Entry<ItemStackHandler, Mode> getEntry(final int id) {
        return (Map.Entry)Iterators.get((Iterator)ImmutableList.copyOf((Collection)this.modeList.entrySet()).iterator(), id);
    }
    
    public LinkedHashMap<ItemStackHandler, Mode> getModeList() {
        return this.modeList;
    }
    
    public enum Mode
    {
        NONE(new ItemStack(Blocks.field_180401_cv), "text.industrialforegoing.button.stone.stopped"), 
        FURNACE(new ItemStack(Blocks.field_150460_al), "text.industrialforegoing.button.stone.furnace"), 
        CRAFT_SMALL(new ItemStack(Blocks.field_150344_f), "text.industrialforegoing.button.stone.two_craft"), 
        GRIND(new ItemStack(Items.field_151046_w), "text.industrialforegoing.button.stone.grind"), 
        CRAFT_BIG(new ItemStack(Blocks.field_150462_ai), "text.industrialforegoing.button.stone.three_craft");
        
        private ItemStack itemStack;
        private String name;
        
        private Mode(final ItemStack itemStack, final String name) {
            this.itemStack = itemStack;
            this.name = name;
        }
        
        public ItemStack getItemStack() {
            return this.itemStack;
        }
        
        public String getName() {
            return this.name;
        }
    }
}
