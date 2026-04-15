// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.List;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.ndrei.teslacorelib.inventory.IFluidTankWrapper;
import net.ndrei.teslacorelib.inventory.ITypedFluidTank;
import net.ndrei.teslacorelib.utils.FluidextensionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.Unit;
import net.ndrei.teslacorelib.localization.LocalizedModText;
import net.ndrei.teslacorelib.localization.LocalizationKt;
import kotlin.jvm.functions.Function1;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.item.EnumDyeColor;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ<\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J4\u0010\u0016\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016J,\u0010\u0017\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lnet/ndrei/teslacorelib/gui/FluidTankPiece;", "Lnet/ndrei/teslacorelib/gui/BasicContainerGuiPiece;", "tile", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "color", "Lnet/minecraft/item/EnumDyeColor;", "tank", "Lnet/minecraftforge/fluids/IFluidTank;", "left", "", "top", "(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraft/item/EnumDyeColor;Lnet/minecraftforge/fluids/IFluidTank;II)V", "drawBackgroundLayer", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "guiX", "guiY", "partialTicks", "", "mouseX", "mouseY", "drawForegroundTopLayer", "mouseClicked", "mouseButton", "Companion", "tesla-core-lib" })
public final class FluidTankPiece extends BasicContainerGuiPiece
{
    private final SidedTileEntity tile;
    private final EnumDyeColor color;
    private final IFluidTank tank;
    private static final int WIDTH = 18;
    private static final int HEIGHT = 54;
    public static final Companion Companion;
    
    @Override
    public void drawBackgroundLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        container.bindDefaultTexture();
        container.drawTexturedRect(this.getLeft(), this.getTop(), 1, 189, this.getWidth(), this.getHeight());
        container.drawTexturedRect(this.getLeft() + 2, this.getTop() + 2, 48, 191, this.getWidth() - 4, this.getHeight() - 4);
        final FluidStack stack = this.tank.getFluid();
        if (stack != null && stack.amount > 0) {
            final int amount = stack.amount * (this.getHeight() - 6) / this.tank.getCapacity();
            if (stack.getFluid() != null) {
                final Fluid fluid = stack.getFluid();
                final int color = fluid.getColor(stack);
                final ResourceLocation still = fluid.getFlowing(stack);
                if (still != null) {
                    final Minecraft field_146297_k = container.field_146297_k;
                    Intrinsics.checkExpressionValueIsNotNull((Object)field_146297_k, "container.mc");
                    TextureAtlasSprite sprite = field_146297_k.func_147117_R().getTextureExtry(still.toString());
                    if (sprite == null) {
                        final Minecraft field_146297_k2 = container.field_146297_k;
                        Intrinsics.checkExpressionValueIsNotNull((Object)field_146297_k2, "container.mc");
                        final TextureMap func_147117_R = field_146297_k2.func_147117_R();
                        Intrinsics.checkExpressionValueIsNotNull((Object)func_147117_R, "container.mc.textureMapBlocks");
                        sprite = func_147117_R.func_174944_f();
                    }
                    final Minecraft field_146297_k3 = container.field_146297_k;
                    Intrinsics.checkExpressionValueIsNotNull((Object)field_146297_k3, "container.mc");
                    field_146297_k3.func_110434_K().func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179131_c((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f, (color >>> 24 & 0xFF) / 255.0f);
                    GlStateManager.func_179147_l();
                    GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
                    final int n = guiX + this.getLeft() + 3;
                    final int n2 = guiY + this.getTop() + 3;
                    final Fluid fluid2 = fluid;
                    Intrinsics.checkExpressionValueIsNotNull((Object)fluid2, "fluid");
                    final int n3 = n2 + (fluid2.isGaseous() ? 0 : (this.getHeight() - 6 - amount));
                    final TextureAtlasSprite textureAtlasSprite = sprite;
                    if (textureAtlasSprite == null) {
                        Intrinsics.throwNpe();
                    }
                    container.func_175175_a(n, n3, textureAtlasSprite, this.getWidth() - 6, amount);
                    GlStateManager.func_179084_k();
                }
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        container.bindDefaultTexture();
        container.drawTexturedRect(this.getLeft() + 2, this.getTop() + 2, 63, 191, this.getWidth() - 4, this.getHeight() - 4);
    }
    
    @Override
    public void drawForegroundTopLayer(@NotNull final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        if (super.isInside(container, mouseX, mouseY)) {
            final FluidStack fluid = this.tank.getFluid();
            final List lines = CollectionsKt.mutableListOf((Object[])new String[] { LocalizationKt.localizeModString("teslacorelib", "fluid tank", "fluid", (Function1<? super LocalizedModText, Unit>)new FluidTankPiece$drawForegroundTopLayer$lines.FluidTankPiece$drawForegroundTopLayer$lines$1(fluid)).func_150254_d(), LocalizationKt.localizeModString("teslacorelib", "fluid tank", "fluid_amount", (Function1<? super LocalizedModText, Unit>)new FluidTankPiece$drawForegroundTopLayer$lines.FluidTankPiece$drawForegroundTopLayer$lines$2(this)).func_150254_d() });
            final InventoryPlayer field_71071_by = container.field_146297_k.field_71439_g.field_71071_by;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_71071_by, "container.mc.player.inventory");
            final ItemStack func_70445_o;
            final ItemStack stack = func_70445_o = field_71071_by.func_70445_o();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_70445_o, "stack");
            if (!func_70445_o.func_190926_b()) {
                final FluidStack bucket = FluidextensionsKt.getContainedFluid(stack);
                lines.add(LocalizationKt.localizeModString("teslacorelib", "fluid tank", "hovering with", (Function1<? super LocalizedModText, Unit>)new FluidTankPiece$drawForegroundTopLayer.FluidTankPiece$drawForegroundTopLayer$1(bucket, stack)).func_150254_d());
                if (bucket != null) {
                    if (FluidextensionsKt.canFillFrom(this.tank, stack)) {
                        lines.add(LocalizationKt.localizeModString("teslacorelib", "fluid tank", "accepting fluid", (Function1<? super LocalizedModText, Unit>)FluidTankPiece$drawForegroundTopLayer.FluidTankPiece$drawForegroundTopLayer$2.INSTANCE).func_150254_d());
                    }
                    else {
                        lines.add(LocalizationKt.localizeModString("teslacorelib", "fluid tank", "not accepting fluid", (Function1<? super LocalizedModText, Unit>)FluidTankPiece$drawForegroundTopLayer.FluidTankPiece$drawForegroundTopLayer$3.INSTANCE).func_150254_d());
                    }
                }
                final ItemStack itemStack = stack;
                final IFluidTank tank = this.tank;
                final ItemStack $receiver = itemStack;
                final IFluidTank it = tank;
                if (FluidextensionsKt.canFillFrom($receiver, (it instanceof ITypedFluidTank && it instanceof IFluidTankWrapper && ((ITypedFluidTank)it).getTankType() == FluidTankType.INPUT) ? ((IFluidTankWrapper)it).getInnerTank() : it)) {
                    lines.add(LocalizationKt.localizeModString("teslacorelib", "fluid tank", "can fill from container", (Function1<? super LocalizedModText, Unit>)FluidTankPiece$drawForegroundTopLayer.FluidTankPiece$drawForegroundTopLayer$5.INSTANCE).func_150254_d());
                }
            }
            container.drawTooltip(lines, mouseX - guiX, mouseY - guiY);
        }
    }
    
    @Override
    public void mouseClicked(@NotNull final BasicTeslaGuiContainer<?> container, final int mouseX, final int mouseY, final int mouseButton) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        super.mouseClicked(container, mouseX, mouseY, mouseButton);
        if (super.isInside(container, mouseX, mouseY)) {
            final InventoryPlayer field_71071_by = container.field_146297_k.field_71439_g.field_71071_by;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_71071_by, "container.mc.player.inventory");
            final ItemStack func_70445_o;
            final ItemStack stack = func_70445_o = field_71071_by.func_70445_o();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_70445_o, "stack");
            if (!func_70445_o.func_190926_b()) {
                final FluidStack bucket = FluidextensionsKt.getContainedFluid(stack);
                final boolean canFill = bucket != null && FluidextensionsKt.canFillFrom(this.tank, stack);
                final ItemStack itemStack = stack;
                final IFluidTank tank = this.tank;
                final ItemStack $receiver = itemStack;
                final IFluidTank it = tank;
                final boolean canDrain = FluidextensionsKt.canFillFrom($receiver, (it instanceof ITypedFluidTank && it instanceof IFluidTankWrapper && ((ITypedFluidTank)it).getTankType() == FluidTankType.INPUT) ? ((IFluidTankWrapper)it).getInnerTank() : it);
                if (canFill || canDrain) {
                    String s;
                    if (mouseButton == 0 && canFill) {
                        s = "FILL_TANK";
                    }
                    else {
                        if (mouseButton != 1 || !canDrain) {
                            return;
                        }
                        s = "DRAIN_TANK";
                    }
                    final String action = s;
                    final NBTTagCompound nbt = this.tile.setupSpecialNBTMessage(action);
                    nbt.func_74782_a("stack", (NBTBase)stack.func_77955_b(new NBTTagCompound()));
                    nbt.func_74768_a("color", this.color.func_176765_a());
                    this.tile.sendToServer(nbt);
                }
            }
        }
    }
    
    public FluidTankPiece(@NotNull final SidedTileEntity tile, @NotNull final EnumDyeColor color, @NotNull final IFluidTank tank, final int left, final int top) {
        Intrinsics.checkParameterIsNotNull((Object)tile, "tile");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        super(left, top, FluidTankPiece.WIDTH, FluidTankPiece.HEIGHT);
        this.tile = tile;
        this.color = color;
        this.tank = tank;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final /* synthetic */ int access$getWIDTH$cp() {
        return FluidTankPiece.WIDTH;
    }
    
    public static final /* synthetic */ int access$getHEIGHT$cp() {
        return FluidTankPiece.HEIGHT;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/gui/FluidTankPiece$Companion;", "", "()V", "HEIGHT", "", "getHEIGHT", "()I", "WIDTH", "getWIDTH", "tesla-core-lib" })
    public static final class Companion
    {
        public final int getWIDTH() {
            return FluidTankPiece.access$getWIDTH$cp();
        }
        
        public final int getHEIGHT() {
            return FluidTankPiece.access$getHEIGHT$cp();
        }
        
        private Companion() {
        }
    }
}
