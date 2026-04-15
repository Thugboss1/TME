// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.magic;

import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.gui.LockedInventoryTogglePiece;
import com.buuz135.industrial.utils.ItemStackUtils;
import java.util.Arrays;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.items.ItemStackHandler;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class PotionEnervatorTile extends CustomElectricMachine
{
    private static final String NBT_ACTION = "action";
    private IFluidTank fluidTank;
    private LockableItemHandler inputGlassBottles;
    private LockableItemHandler inputIngredients;
    private ItemStackHandler outputPotions;
    private int action;
    
    public PotionEnervatorTile() {
        super(PotionEnervatorTile.class.getName().hashCode());
        this.action = 0;
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.initInputInventories();
        this.initOutputInventories();
    }
    
    private void initInputInventories() {
        this.fluidTank = this.addFluidTank(FluidRegistry.WATER, 8000, EnumDyeColor.BLUE, "Water tank", new BoundingRectangle(44, 25, 18, 54));
        this.inputGlassBottles = new LockableItemHandler(1) {
            protected void onContentsChanged(final int slot) {
                PotionEnervatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.inputGlassBottles, EnumDyeColor.ORANGE, "Glass bottles input", new BoundingRectangle(82, 61, 18, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b().equals(Items.field_151069_bo);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.inputGlassBottles, "pot_ener_in_glass");
        this.inputIngredients = new LockableItemHandler(5) {
            protected void onContentsChanged(final int slot) {
                PotionEnervatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.inputIngredients, EnumDyeColor.GREEN, "Ingredients items", new BoundingRectangle(82, 25, 90, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                if (PotionEnervatorTile.this.inputIngredients.getLocked()) {
                    return super.canInsertItem(slot, stack);
                }
                if (stack.func_77973_b().equals(Items.field_151069_bo)) {
                    return false;
                }
                if (slot == 0) {
                    return stack.func_77973_b().equals(Items.field_151075_bm);
                }
                return !stack.func_77973_b().equals(Items.field_151075_bm);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.inputIngredients, "pot_ener_in");
        this.registerSyncIntPart("action", nbtTagInt -> this.action = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.action), SyncProviderLevel.GUI);
    }
    
    private void initOutputInventories() {
        this.outputPotions = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                PotionEnervatorTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outputPotions, EnumDyeColor.PURPLE, "Potions items", 118, 61, 3, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outputPotions, "pot_ener_out");
    }
    
    @Override
    public void protectedUpdate() {
        super.protectedUpdate();
        if (this.inputIngredients.getLocked() != this.inputGlassBottles.getLocked()) {
            this.toggleInventoryLock(EnumDyeColor.GREEN);
        }
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer<?>)container);
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(0, 0, 16, 16, new ResourceLocation("industrialforegoing", "textures/gui/machines.png"), 16, 16) {
            public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                container.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("industrialforegoing", "textures/gui/machines.png"));
                if (PotionEnervatorTile.this.action == 0) {
                    container.drawTexturedRect(83, 44, 78, 48, 15, 15);
                }
                else {
                    container.drawTexturedRect(18 * (PotionEnervatorTile.this.action + 3) + 11, 43, 78, 32, 15, 15);
                }
            }
            
            public void drawForegroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
                super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
                if (PotionEnervatorTile.this.action == 0) {
                    if (mouseX - guiX > 83 && mouseY - guiY > 44 && mouseX - guiX < 98 && mouseY - guiY <= 59) {
                        container.drawTooltip((List)Arrays.asList("Filling with water"), mouseX - guiX, mouseY - guiY);
                    }
                }
                else if (mouseX - guiX > 18 * (PotionEnervatorTile.this.action + 3) + 11 && mouseY - guiY > 43 && mouseX - guiX < 18 * (PotionEnervatorTile.this.action + 3) + 11 + 15 && mouseY - guiY <= 58) {
                    container.drawTooltip((List)Arrays.asList("Adding ingredient"), mouseX - guiX, mouseY - guiY);
                }
            }
        });
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(82, 61, 0, 0, new ResourceLocation("industrialforegoing", "textures/gui/machines.png"), 0, 0) {
            public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
            }
            
            public void drawMiddleLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                super.drawMiddleLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
                if (PotionEnervatorTile.this.inputGlassBottles.getStackInSlot(0).func_190926_b() && PotionEnervatorTile.this.inputGlassBottles.getFilterStack(0).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151069_bo), container.getGuiLeft() + 72 + 11, container.getGuiTop() + 26 + 36, 8);
                }
                if (PotionEnervatorTile.this.inputIngredients.getStackInSlot(0).func_190926_b() && PotionEnervatorTile.this.inputIngredients.getFilterStack(0).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151075_bm), container.getGuiLeft() + 72 + 11, container.getGuiTop() + 26, 8);
                }
                if (PotionEnervatorTile.this.inputIngredients.getStackInSlot(1).func_190926_b() && PotionEnervatorTile.this.inputIngredients.getFilterStack(1).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151137_ax), container.getGuiLeft() + 90 + 11, container.getGuiTop() + 26, 9);
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151016_H), container.getGuiLeft() + 90 + 11, container.getGuiTop() + 26, 8);
                }
                if (PotionEnervatorTile.this.inputIngredients.getStackInSlot(2).func_190926_b() && PotionEnervatorTile.this.inputIngredients.getFilterStack(2).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151102_aT), container.getGuiLeft() + 108 + 11, container.getGuiTop() + 26, 9);
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151114_aO), container.getGuiLeft() + 108 + 11, container.getGuiTop() + 26, 8);
                }
                if (PotionEnervatorTile.this.inputIngredients.getStackInSlot(3).func_190926_b() && PotionEnervatorTile.this.inputIngredients.getFilterStack(3).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151071_bq), container.getGuiLeft() + 126 + 11, container.getGuiTop() + 26, 9);
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151064_bs), container.getGuiLeft() + 126 + 11, container.getGuiTop() + 26, 8);
                }
                if (PotionEnervatorTile.this.inputIngredients.getStackInSlot(4).func_190926_b() && PotionEnervatorTile.this.inputIngredients.getFilterStack(4).func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151073_bk), container.getGuiLeft() + 144 + 11, container.getGuiTop() + 26, 9);
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_185157_bK), container.getGuiLeft() + 144 + 11, container.getGuiTop() + 26, 8);
                }
            }
        });
        pieces.add(1, (IGuiContainerPiece)new LockedInventoryTogglePiece(135, 83, (SidedTileEntity)this, EnumDyeColor.ORANGE));
        return pieces;
    }
    
    public float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (this.action > 5) {
            this.action = 0;
        }
        if (this.action != 0 && this.outputPotions.getStackInSlot(0).func_190926_b() && this.outputPotions.getStackInSlot(1).func_190926_b() && this.outputPotions.getStackInSlot(2).func_190926_b()) {
            this.action = 0;
            this.partialSync("action", true);
            return 1.0f;
        }
        if (this.action == 0 && this.inputGlassBottles.getStackInSlot(0).func_190916_E() >= 3 && ItemHandlerHelper.insertItem((IItemHandler)this.outputPotions, new ItemStack((Item)Items.field_151068_bn, 3), true).func_190926_b() && this.fluidTank.getFluidAmount() >= 3000) {
            final ItemStack bottles = new ItemStack((Item)Items.field_151068_bn, 3);
            final NBTTagCompound c = new NBTTagCompound();
            c.func_74778_a("Potion", "minecraft:water");
            bottles.func_77982_d(c);
            ItemHandlerHelper.insertItem((IItemHandler)this.outputPotions, bottles, false);
            this.fluidTank.drain(3000, true);
            this.inputGlassBottles.getStackInSlot(0).func_190920_e(this.inputGlassBottles.getStackInSlot(0).func_190916_E() - 3);
            this.action = 1;
            this.partialSync("action", true);
            return 1.0f;
        }
        if (this.action > 0) {
            final ItemStack ingredient = this.inputIngredients.getStackInSlot(this.action - 1);
            if (!ingredient.func_190926_b()) {
                final NonNullList<ItemStack> potions = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                potions.add((Object)this.outputPotions.getStackInSlot(0));
                potions.add((Object)this.outputPotions.getStackInSlot(1));
                potions.add((Object)this.outputPotions.getStackInSlot(2));
                if (BrewingRecipeRegistry.hasOutput((ItemStack)potions.get(0), ingredient)) {
                    BrewingRecipeRegistry.brewPotions((NonNullList)potions, ingredient, new int[] { 0, 1, 2 });
                    for (int i = 0; i < 3; ++i) {
                        this.outputPotions.setStackInSlot(i, (ItemStack)potions.get(i));
                    }
                    ++this.action;
                    ingredient.func_190920_e(ingredient.func_190916_E() - 1);
                    if (this.action > 5) {
                        this.action = 0;
                    }
                    this.partialSync("action", true);
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound tagCompound = super.func_189515_b(compound);
        tagCompound.func_74768_a("action", this.action);
        return tagCompound;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (!compound.func_74764_b("action")) {
            this.action = 0;
        }
        else {
            this.action = compound.func_74762_e("action");
        }
    }
    
    public IFluidTank getFluidTank() {
        return this.fluidTank;
    }
    
    public ItemStackHandler getOutputPotions() {
        return this.outputPotions;
    }
}
