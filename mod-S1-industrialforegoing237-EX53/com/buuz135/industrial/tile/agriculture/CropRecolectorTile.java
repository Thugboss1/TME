// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.Arrays;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.gui.ToggleButtonPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.item.addon.LeafShearingAddonItem;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.tile.block.CropRecolectorBlock;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import java.util.Comparator;
import com.buuz135.industrial.registry.IFRegistries;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.ItemStackUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import com.buuz135.industrial.api.plant.PlantRecollectable;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class CropRecolectorTile extends WorkingAreaElectricMachine
{
    private static String NBT_POINTER;
    private static String NBT_OPERATION;
    private static String NBT_TYPE;
    private IFluidTank sludge;
    private ItemStackHandler outItems;
    private int pointer;
    private int operationAmount;
    private PlantRecollectable.Type type;
    
    public CropRecolectorTile() {
        super(CropRecolectorTile.class.getName().hashCode());
        this.type = PlantRecollectable.Type.ANY;
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.sludge = this.addFluidTank((Fluid)FluidsRegistry.SLUDGE, 8000, EnumDyeColor.BLACK, "Sludge tank", new BoundingRectangle(50, 25, 18, 54));
        this.outItems = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                CropRecolectorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Crops output", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "outItems");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (ItemStackUtils.isInventoryFull(this.outItems)) {
            return 0.0f;
        }
        final List<BlockPos> blockPos = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        boolean shouldPointerIncrease = true;
        boolean didWork = false;
        if (this.pointer < blockPos.size() && BlockUtils.canBlockBeBroken(this.field_145850_b, blockPos.get(this.pointer))) {
            final BlockPos pos = blockPos.get(this.pointer);
            final IBlockState state = this.field_145850_b.func_180495_p((BlockPos)blockPos.get(this.pointer));
            final Optional<PlantRecollectable> recollectable = IFRegistries.PLANT_RECOLLECTABLES_REGISTRY.getValuesCollection().stream().sorted(Comparator.comparingInt(PlantRecollectable::getPriority)).filter(iPlantRecollectable -> iPlantRecollectable.canBeHarvested(this.field_145850_b, pos, state) && (this.type == PlantRecollectable.Type.ANY || this.type == iPlantRecollectable.getRecollectableType())).findFirst();
            if (recollectable.isPresent()) {
                final PlantRecollectable plantRecollectable = recollectable.get();
                ++this.operationAmount;
                final List<ItemStack> items = plantRecollectable.doHarvestOperation(this.field_145850_b, pos, state, this.hasShearingAddon(), this.operationAmount);
                if (items != null && !items.isEmpty()) {
                    this.insertItems(items, this.outItems);
                }
                if (!plantRecollectable.shouldCheckNextPlant(this.field_145850_b, pos, state)) {
                    shouldPointerIncrease = false;
                }
            }
            didWork = recollectable.isPresent();
        }
        if (shouldPointerIncrease) {
            ++this.pointer;
            this.operationAmount = 0;
        }
        if (this.pointer >= blockPos.size()) {
            this.pointer = 0;
        }
        return didWork ? 1.0f : 0.1f;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound tagCompound = super.func_189515_b(compound);
        tagCompound.func_74768_a(CropRecolectorTile.NBT_POINTER, this.pointer);
        tagCompound.func_74768_a(CropRecolectorTile.NBT_OPERATION, this.operationAmount);
        tagCompound.func_74778_a(CropRecolectorTile.NBT_TYPE, this.type.name());
        return tagCompound;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.pointer = compound.func_74762_e(CropRecolectorTile.NBT_POINTER);
        this.operationAmount = compound.func_74762_e(CropRecolectorTile.NBT_OPERATION);
        this.type = PlantRecollectable.Type.ANY;
        if (compound.func_74764_b(CropRecolectorTile.NBT_TYPE)) {
            this.type = PlantRecollectable.Type.valueOf(compound.func_74779_i(CropRecolectorTile.NBT_TYPE));
        }
    }
    
    private void insertItems(final List<ItemStack> drops, final ItemStackHandler outItems) {
        for (final ItemStack stack : drops) {
            ItemHandlerHelper.insertItem((IItemHandler)outItems, stack, false);
        }
        if (this.sludge.getFluidAmount() < this.sludge.getCapacity()) {
            this.sludge.fill(new FluidStack((Fluid)FluidsRegistry.SLUDGE, ((CropRecolectorBlock)this.func_145838_q()).getSludgeOperation() * drops.size()), true);
        }
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.sludge);
    }
    
    public boolean hasShearingAddon() {
        return this.hasAddon((Class)LeafShearingAddonItem.class);
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
        pieces.add((IGuiContainerPiece)new ToggleButtonPiece(118, 84, 13, 13, 0) {
            protected int getCurrentState() {
                return CropRecolectorTile.this.type.ordinal();
            }
            
            protected void renderState(final BasicTeslaGuiContainer container, final int state, final BoundingRectangle box) {
            }
            
            public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
                container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
                container.drawTexturedRect(this.getLeft() - 1, this.getTop() - 1, 49, 56, 16, 16);
                if (CropRecolectorTile.this.type == PlantRecollectable.Type.TREE) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Blocks.field_150345_g, 1, 4), this.getLeft() + guiX - 2, this.getTop() + guiY - 3, 9);
                }
                else if (CropRecolectorTile.this.type == PlantRecollectable.Type.PLANT) {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151075_bm), this.getLeft() + guiX - 2, this.getTop() + guiY - 2, 9);
                }
                else {
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Items.field_151075_bm), this.getLeft() + guiX, this.getTop() + guiY - 3, 9);
                    ItemStackUtils.renderItemIntoGUI(new ItemStack(Blocks.field_150345_g, 1, 1), this.getLeft() + guiX - 2, this.getTop() + guiY - 4, 8);
                }
            }
            
            protected void clicked() {
                CropRecolectorTile.this.sendToServer(CropRecolectorTile.this.setupSpecialNBTMessage("NEXT_PLANT_TYPE"));
            }
            
            @NotNull
            protected List<String> getStateToolTip(final int state) {
                return Arrays.asList(new TextComponentTranslation("text.industrialforegoing.button.gather." + CropRecolectorTile.this.type.name().toLowerCase(), new Object[0]).func_150254_d());
            }
        });
        return pieces;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @NotNull final NBTTagCompound compound) {
        if (messageType != null && messageType.equalsIgnoreCase("NEXT_PLANT_TYPE")) {
            this.type = PlantRecollectable.Type.values()[(this.type.ordinal() + 1) % PlantRecollectable.Type.values().length];
            this.func_70296_d();
            this.forceSync();
        }
        return super.processClientMessage(messageType, compound);
    }
    
    static {
        CropRecolectorTile.NBT_POINTER = "pointer";
        CropRecolectorTile.NBT_OPERATION = "operation";
        CropRecolectorTile.NBT_TYPE = "type";
    }
}
