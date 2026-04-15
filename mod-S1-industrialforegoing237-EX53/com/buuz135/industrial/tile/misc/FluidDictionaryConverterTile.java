// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraftforge.fluids.FluidStack;
import net.ndrei.teslacorelib.TeslaCoreLib;
import com.buuz135.industrial.proxy.client.infopiece.ArrowInfoPiece;
import java.util.Arrays;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidUtil;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidRegistry;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagInt;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.buuz135.industrial.api.recipe.FluidDictionaryEntry;
import net.minecraftforge.fluids.IFluidTank;
import java.util.List;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class FluidDictionaryConverterTile extends CustomSidedTileEntity
{
    public static List<String> INPUT_LIST;
    private IFluidTank input;
    private IFluidTank output;
    private int inputPointer;
    private int outputPointer;
    
    public FluidDictionaryConverterTile() {
        super(FluidDictionaryConverterTile.class.getName().hashCode());
        this.inputPointer = 0;
        this.outputPointer = 0;
    }
    
    public static List<String> getOutputListFromFluid(final String input) {
        return FluidDictionaryEntry.FLUID_DICTIONARY_RECIPES.stream().filter(entry -> entry.getFluidOrigin().equals(input)).map((Function<? super Object, ?>)FluidDictionaryEntry::getFluidResult).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public static FluidDictionaryEntry getRecipe(final String input, final String output) {
        return FluidDictionaryEntry.FLUID_DICTIONARY_RECIPES.stream().filter(entry -> entry.getFluidOrigin().equals(input) && entry.getFluidResult().equals(output)).findFirst().orElse(null);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.input = this.addSimpleFluidTank(8000, "input", EnumDyeColor.BLUE, 60, 25, FluidTankType.INPUT, fluidStack -> true, fluidStack -> false);
        this.output = this.addSimpleFluidTank(8000, "output", EnumDyeColor.ORANGE, 115, 25, FluidTankType.OUTPUT, fluidStack -> false, fluidStack -> true);
        this.registerSyncIntPart("input", nbtTagInt -> this.inputPointer = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.inputPointer), SyncProviderLevel.GUI);
        this.registerSyncIntPart("output", nbtTagInt -> this.outputPointer = nbtTagInt.func_150287_d(), () -> new NBTTagInt(this.outputPointer), SyncProviderLevel.GUI);
    }
    
    protected void innerUpdate() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (WorkUtils.isDisabled(this.field_145854_h)) {
            return;
        }
        if (this.inputPointer > FluidDictionaryConverterTile.INPUT_LIST.size() || this.inputPointer < 0) {
            this.inputPointer = 0;
            this.partialSync("input", true);
        }
        if (this.inputPointer == 0 && this.outputPointer != 0) {
            this.outputPointer = 0;
            this.partialSync("output", true);
        }
        if (this.inputPointer == 0 || this.outputPointer == 0) {
            return;
        }
        if (this.input.getFluidAmount() >= 100) {
            if (!this.input.getFluid().getFluid().getName().equals(FluidDictionaryConverterTile.INPUT_LIST.get(this.inputPointer - 1))) {
                return;
            }
            final FluidDictionaryEntry entry = getRecipe(FluidDictionaryConverterTile.INPUT_LIST.get(this.inputPointer - 1), getOutputListFromFluid(FluidDictionaryConverterTile.INPUT_LIST.get(this.inputPointer - 1)).get(this.outputPointer - 1));
            if (entry != null) {
                final int fillAmount = (int)Math.floor(100.0 * entry.getRatio());
                if (this.output.fill(FluidRegistry.getFluidStack(entry.getFluidResult(), fillAmount), false) == fillAmount) {
                    this.input.drain(100, true);
                    this.output.fill(FluidRegistry.getFluidStack(entry.getFluidResult(), fillAmount), true);
                }
            }
        }
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    protected boolean shouldAddFluidItemsInventory() {
        return false;
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        this.inputPointer = compound.func_74762_e("PointerInput");
        this.outputPointer = compound.func_74762_e("PointerOutput");
        super.func_145839_a(compound);
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull NBTTagCompound compound) {
        compound = super.func_189515_b(compound);
        compound.func_74768_a("PointerInput", this.inputPointer);
        compound.func_74768_a("PointerOutput", this.outputPointer);
        return compound;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @NotNull final NBTTagCompound compound) {
        if (messageType == null) {
            return super.processClientMessage(messageType, compound);
        }
        if (messageType.equals("NEXT_INPUT")) {
            this.inputPointer = (this.inputPointer + 1) % (FluidDictionaryConverterTile.INPUT_LIST.size() + 1);
            this.outputPointer = 0;
            this.partialSync("input", true);
            this.partialSync("output", true);
        }
        if (messageType.equals("PREV_INPUT")) {
            --this.inputPointer;
            if (this.inputPointer < 0) {
                this.inputPointer = FluidDictionaryConverterTile.INPUT_LIST.size();
            }
            this.outputPointer = 0;
            this.partialSync("input", true);
            this.partialSync("output", true);
        }
        if (messageType.equals("NEXT_OUTPUT") && this.inputPointer != 0) {
            this.outputPointer = (this.outputPointer + 1) % (getOutputListFromFluid(FluidDictionaryConverterTile.INPUT_LIST.get(this.inputPointer - 1)).size() + 1);
            this.partialSync("output", true);
        }
        if (messageType.equals("PREV_OUTPUT") && this.inputPointer != 0) {
            --this.outputPointer;
            if (this.outputPointer < 0) {
                this.outputPointer = getOutputListFromFluid(FluidDictionaryConverterTile.INPUT_LIST.get(this.inputPointer - 1)).size();
            }
            this.partialSync("output", true);
        }
        return super.processClientMessage(messageType, compound);
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer)container);
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(84, 45, 25, 18, new ResourceLocation("industrialforegoing", "textures/gui/jei.png"), 24, 5));
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(40, 43, 18, 18, new ResourceLocation("industrialforegoing", "textures/gui/machines.png"), 1, 168) {
            public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
                if (FluidDictionaryConverterTile.this.inputPointer == 0) {
                    container.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("teslacorelib", "textures/gui/basic-machine.png"));
                    container.drawTexturedRect(this.getLeft() + 2, this.getTop() + 2, 146, 210, 14, 14);
                }
                else if (FluidDictionaryConverterTile.this.inputPointer - 1 < FluidDictionaryConverterTile.INPUT_LIST.size()) {
                    final String fluidName = FluidDictionaryConverterTile.INPUT_LIST.get(FluidDictionaryConverterTile.this.inputPointer - 1);
                    if (FluidRegistry.isFluidRegistered(fluidName)) {
                        final ItemStack stack = FluidUtil.getFilledBucket(FluidRegistry.getFluidStack(fluidName, 1000));
                        if (!stack.func_190926_b()) {
                            container.field_146297_k.func_175599_af().func_175042_a(stack, guiX + this.getLeft() + 1, guiY + this.getTop() + 1);
                        }
                    }
                }
            }
            
            public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
                super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
                if (!this.isInside((BasicTeslaGuiContainer)container, mouseX, mouseY)) {
                    return;
                }
                if (FluidDictionaryConverterTile.this.inputPointer <= 0) {
                    container.drawTooltip((List)Arrays.asList(new TextComponentTranslation("text.industrialforegoing.button.none", new Object[0]).func_150261_e()), mouseX - guiX, mouseY - guiY);
                }
                else if (FluidDictionaryConverterTile.this.inputPointer - 1 < FluidDictionaryConverterTile.INPUT_LIST.size()) {
                    final String fluidName = FluidDictionaryConverterTile.INPUT_LIST.get(FluidDictionaryConverterTile.this.inputPointer - 1);
                    if (FluidRegistry.isFluidRegistered(fluidName)) {
                        final ItemStack stack = FluidUtil.getFilledBucket(FluidRegistry.getFluidStack(fluidName, 1000));
                        if (!stack.func_190926_b()) {
                            container.drawTooltip(container.func_191927_a(stack), mouseX - guiX, mouseY - guiY);
                        }
                        else {
                            container.drawTooltip((List)Arrays.asList(FluidRegistry.getFluidStack(fluidName, 1000).getLocalizedName()), mouseX - guiX, mouseY - guiY);
                        }
                    }
                }
            }
        });
        pieces.add((IGuiContainerPiece)new BasicRenderedGuiPiece(136, 43, 18, 18, new ResourceLocation("industrialforegoing", "textures/gui/machines.png"), 1, 168) {
            public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
                super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
                if (FluidDictionaryConverterTile.this.outputPointer <= 0) {
                    container.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("teslacorelib", "textures/gui/basic-machine.png"));
                    container.drawTexturedRect(this.getLeft() + 2, this.getTop() + 2, 146, 210, 14, 14);
                }
                else if (FluidDictionaryConverterTile.this.inputPointer > 0 && FluidDictionaryConverterTile.this.inputPointer - 1 < FluidDictionaryConverterTile.INPUT_LIST.size()) {
                    final List<String> names = FluidDictionaryConverterTile.getOutputListFromFluid(FluidDictionaryConverterTile.INPUT_LIST.get(FluidDictionaryConverterTile.this.inputPointer - 1));
                    if (FluidDictionaryConverterTile.this.outputPointer - 1 < names.size()) {
                        final String fluidName = names.get(FluidDictionaryConverterTile.this.outputPointer - 1);
                        if (FluidRegistry.isFluidRegistered(fluidName)) {
                            final ItemStack stack = FluidUtil.getFilledBucket(FluidRegistry.getFluidStack(fluidName, 1000));
                            if (!stack.func_190926_b()) {
                                container.field_146297_k.func_175599_af().func_175042_a(stack, guiX + this.getLeft() + 1, guiY + this.getTop() + 1);
                            }
                        }
                    }
                }
            }
            
            public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
                super.drawForegroundTopLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
                if (!this.isInside((BasicTeslaGuiContainer)container, mouseX, mouseY)) {
                    return;
                }
                if (FluidDictionaryConverterTile.this.outputPointer == 0) {
                    container.drawTooltip((List)Arrays.asList(new TextComponentTranslation("text.industrialforegoing.button.none", new Object[0]).func_150261_e()), mouseX - guiX, mouseY - guiY);
                }
                else {
                    final List<String> names = FluidDictionaryConverterTile.getOutputListFromFluid(FluidDictionaryConverterTile.INPUT_LIST.get(FluidDictionaryConverterTile.this.inputPointer - 1));
                    if (FluidDictionaryConverterTile.this.outputPointer - 1 < names.size()) {
                        final String fluidName = names.get(FluidDictionaryConverterTile.this.outputPointer - 1);
                        if (FluidRegistry.isFluidRegistered(fluidName)) {
                            final ItemStack stack = FluidUtil.getFilledBucket(FluidRegistry.getFluidStack(fluidName, 1000));
                            if (!stack.func_190926_b()) {
                                container.drawTooltip(container.func_191927_a(stack), mouseX - guiX, mouseY - guiY);
                            }
                        }
                    }
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(42, 26, 17, 72, "text.industrialforegoing.button.decrease_fluid") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    FluidDictionaryConverterTile.this.sendToServer(FluidDictionaryConverterTile.this.setupSpecialNBTMessage("PREV_INPUT"));
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(42, 65, 33, 72, "text.industrialforegoing.button.increase_fluid") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    FluidDictionaryConverterTile.this.sendToServer(FluidDictionaryConverterTile.this.setupSpecialNBTMessage("NEXT_INPUT"));
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(138, 26, 17, 72, "text.industrialforegoing.button.decrease_fluid") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    FluidDictionaryConverterTile.this.sendToServer(FluidDictionaryConverterTile.this.setupSpecialNBTMessage("PREV_OUTPUT"));
                }
            }
        });
        pieces.add((IGuiContainerPiece)new ArrowInfoPiece(138, 65, 33, 72, "text.industrialforegoing.button.increase_fluid") {
            protected void clicked() {
                if (TeslaCoreLib.INSTANCE.isClientSide()) {
                    FluidDictionaryConverterTile.this.sendToServer(FluidDictionaryConverterTile.this.setupSpecialNBTMessage("NEXT_OUTPUT"));
                }
            }
        });
        return pieces;
    }
    
    static {
        FluidDictionaryConverterTile.INPUT_LIST = FluidDictionaryEntry.FLUID_DICTIONARY_RECIPES.stream().map((Function<? super Object, ?>)FluidDictionaryEntry::getFluidOrigin).distinct().collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
