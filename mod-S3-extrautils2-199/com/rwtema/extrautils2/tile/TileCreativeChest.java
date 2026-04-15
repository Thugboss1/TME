// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerBase;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowBase;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileCreativeChest extends XUTile implements IDynamicHandler
{
    public NBTSerializable.NBTStack heldStack;
    public IItemHandler handler;
    
    public TileCreativeChest() {
        this.heldStack = this.registerNBT("held_stack", new NBTSerializable.NBTStack());
        this.handler = (IItemHandler)new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
            }
            
            public int getSlots() {
                return 1;
            }
            
            @ItemStackNonNull
            public ItemStack getStackInSlot(final int slot) {
                final ItemStack raw = TileCreativeChest.this.heldStack.getRaw();
                if (StackHelper.isNull(raw)) {
                    return StackHelper.empty();
                }
                return ItemHandlerHelper.copyStackWithSize(raw, raw.func_77976_d());
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                return stack;
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                final ItemStack raw = TileCreativeChest.this.heldStack.getRaw();
                if (StackHelper.isNull(raw)) {
                    return StackHelper.empty();
                }
                return TileCreativeChest.this.heldStack.getCopy(Math.min(amount, raw.func_77976_d()));
            }
        };
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.handler;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerCreativeChest(this, player);
    }
    
    public static class ContainerCreativeChest extends DynamicContainerTile
    {
        public ContainerCreativeChest(final TileCreativeChest tileCreativeChest, final EntityPlayer player) {
            super(tileCreativeChest);
            this.addTitle(Lang.getItemName(XU2Entries.creativeChest.value));
            this.crop();
            final int arrow_w = 11;
            this.addWidget(new WidgetProgressArrowBase(85 - arrow_w, this.height));
            this.addWidget(new WidgetSlotItemHandler(new SingleStackHandlerBase() {
                @ItemStackNonNull
                @Override
                public ItemStack getStack() {
                    final ItemStack raw = tileCreativeChest.heldStack.getRaw();
                    if (StackHelper.isNull(raw)) {
                        return StackHelper.empty();
                    }
                    return ItemHandlerHelper.copyStackWithSize(raw, raw.func_77976_d());
                }
                
                @Override
                public void setStack(@ItemStackNonNull final ItemStack stack) {
                    tileCreativeChest.heldStack.setStackRaw(stack);
                }
            }, 0, 85 - arrow_w - 4 - 18, this.height) {
                public boolean func_75214_a(final ItemStack stack) {
                    return isCreativeMode(player) && super.func_75214_a(stack);
                }
                
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return isCreativeMode(player) && super.func_82869_a(playerIn);
                }
                
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    if (!isCreativeMode(player)) {
                        GlStateManager.func_179124_c(0.5f, 0.5f, 0.5f);
                    }
                    gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
                    GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                }
            });
            this.addWidget(new WidgetSlotItemHandler(tileCreativeChest.handler, 0, 85 + arrow_w + 4, this.height) {
                public boolean func_75214_a(final ItemStack stack) {
                    return false;
                }
                
                public int func_178170_b(final ItemStack stack) {
                    return 0;
                }
                
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    if (!this.func_75216_d()) {
                        GlStateManager.func_179124_c(0.5f, 0.5f, 0.5f);
                    }
                    gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
                    GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                }
            });
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        private static boolean isCreativeMode(final EntityPlayer player) {
            return ExtraUtils2.allowNonCreativeConfig || player.field_71075_bZ.field_75098_d;
        }
    }
}
