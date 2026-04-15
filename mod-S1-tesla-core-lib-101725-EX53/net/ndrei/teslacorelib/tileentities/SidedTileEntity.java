// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.tileentities;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.nbt.NBTTagByte;
import java.util.function.Supplier;
import net.minecraft.nbt.NBTTagString;
import java.util.function.Consumer;
import net.ndrei.teslacorelib.capabilities.inventory.ISidedItemHandlerConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.JvmOverloads;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ndrei.teslacorelib.render.HudInfoRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.ndrei.teslacorelib.items.TeslaWrench;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import net.ndrei.teslacorelib.utils.MiscextensionsKt;
import java.awt.Color;
import net.ndrei.teslacorelib.render.HudInfoLine;
import net.minecraftforge.common.capabilities.Capability;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.state.IBlockState;
import net.ndrei.teslacorelib.blocks.AxisAlignedBlock;
import net.minecraft.block.properties.IProperty;
import net.ndrei.teslacorelib.blocks.OrientedBlock;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import net.ndrei.teslacorelib.utils.FluidextensionsKt;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.FluidTankPiece;
import net.minecraftforge.fluids.FluidStack;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.ndrei.teslacorelib.inventory.ColoredFluidHandler;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import java.util.List;
import net.ndrei.teslacorelib.items.BaseAddon;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.ndrei.teslacorelib.inventory.ISyncTarget;
import net.ndrei.teslacorelib.inventory.ISyncProvider;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.minecraftforge.items.IItemHandler;
import kotlin.NoWhenBranchMatchedException;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import net.ndrei.teslacorelib.inventory.SyncItemHandler;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import kotlin.jvm.functions.Function2;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.items.ItemStackHandler;
import net.ndrei.teslacorelib.inventory.SidedFluidHandler;
import net.ndrei.teslacorelib.inventory.SidedItemHandler;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.capabilities.inventory.SidedItemHandlerConfig;
import kotlin.Metadata;
import net.ndrei.teslacorelib.inventory.IRedstoneControlledMachine;
import net.ndrei.teslacorelib.capabilities.wrench.ITeslaWrenchHandler;
import net.ndrei.teslacorelib.capabilities.container.IGuiContainerProvider;
import net.ndrei.teslacorelib.render.IHudInfoProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u00ef\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n*\u0001!\b&\u0018\u0000 \u00cf\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u00cf\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010N\u001a\u00020\u00152\u0006\u0010O\u001a\u00020PH\u0014J\u001e\u0010Q\u001a\u00020R2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T012\u0006\u0010U\u001a\u00020)H\u0014J6\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00072\b\u0010[\u001a\u0004\u0018\u00010\u00192\b\u0010\\\u001a\u0004\u0018\u00010]2\b\u0010^\u001a\u0004\u0018\u00010)H\u0004J.\u0010V\u001a\u00020R2\u0006\u0010_\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\u00192\b\u0010\\\u001a\u0004\u0018\u00010]2\b\u0010^\u001a\u0004\u0018\u00010)H\u0004J6\u0010V\u001a\u00020R2\u0006\u0010_\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\u00192\b\u0010\\\u001a\u0004\u0018\u00010]2\b\u0010^\u001a\u0004\u0018\u00010)2\u0006\u0010`\u001a\u00020\u0015H\u0004J\u001a\u0010V\u001a\u00020R2\u0006\u0010_\u001a\u00020W2\b\u0010U\u001a\u0004\u0018\u00010)H\u0004J\u0010\u0010a\u001a\u00020R2\u0006\u0010b\u001a\u00020cH\u0004J\u0018\u0010d\u001a\u00020R2\u0006\u0010b\u001a\u00020\n2\u0006\u0010e\u001a\u00020]H\u0004Jj\u0010f\u001a\u00020W2\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020]2\u0006\u0010[\u001a\u00020\u00192\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00072\b\b\u0002\u0010i\u001a\u00020j2\u0016\b\u0002\u0010k\u001a\u0010\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u0015\u0018\u00010l2\u0016\b\u0002\u0010n\u001a\u0010\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u0015\u0018\u00010lH\u0004J\u00c3\u0001\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020\u00072\u0006\u0010e\u001a\u00020]2\u0006\u0010[\u001a\u00020\u00192\u0006\u0010r\u001a\u00020]2\u0006\u0010^\u001a\u00020)2:\b\u0002\u0010s\u001a4\u0012\u0013\u0012\u00110P¢\u0006\f\bu\u0012\b\b\\\u0012\u0004\b\b(O\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bu\u0012\b\b\\\u0012\u0004\b\b(v\u0012\u0004\u0012\u00020\u0015\u0018\u00010t2:\b\u0002\u0010w\u001a4\u0012\u0013\u0012\u00110P¢\u0006\f\bu\u0012\b\b\\\u0012\u0004\b\b(O\u0012\u0013\u0012\u00110\u0007¢\u0006\f\bu\u0012\b\b\\\u0012\u0004\b\b(v\u0012\u0004\u0012\u00020\u0015\u0018\u00010t2\b\b\u0002\u0010x\u001a\u00020\u00152\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u0007H\u0004¢\u0006\u0002\u0010zJ\b\u0010{\u001a\u00020\u0015H\u0016J\b\u0010|\u001a\u00020RH\u0002J\b\u0010}\u001a\u00020RH\u0005J\b\u0010~\u001a\u00020RH\u0004J/\u0010\u007f\u001a\u0005\u0018\u0001H\u0080\u0001\"\t\b\u0000\u0010\u0080\u0001*\u00020\u00112\u0011\u0010\u0081\u0001\u001a\f\u0012\u0005\u0012\u0003H\u0080\u0001\u0018\u00010\u0082\u0001H\u0004¢\u0006\u0003\u0010\u0083\u0001J'\u0010\u0084\u0001\u001a\u00020P\"\t\b\u0000\u0010\u0080\u0001*\u00020\u00112\u0011\u0010\u0081\u0001\u001a\f\u0012\u0005\u0012\u0003H\u0080\u0001\u0018\u00010\u0082\u0001H\u0004J4\u0010\u0085\u0001\u001a\u0005\u0018\u0001H\u0080\u0001\"\u0005\b\u0000\u0010\u0080\u00012\u000f\u0010\u0086\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0080\u00010\u0087\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0003\u0010\u0088\u0001J!\u0010\u0089\u0001\u001a\u0007\u0012\u0002\b\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00072\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0016J\n\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0014J\n\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0014J!\u0010\u0091\u0001\u001a\u0007\u0012\u0002\b\u00030\u0092\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00072\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0016J\u001d\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020T012\f\u0010\u0094\u0001\u001a\u0007\u0012\u0002\b\u00030\u0092\u0001H\u0016J\u0019\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00102\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001dH\u0016J\u0014\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0006\u0010[\u001a\u00020\u0019H\u0004J\u0019\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010[\u001a\u00020\u0019H\u0016¢\u0006\u0003\u0010\u0099\u0001J\u0017\u0010\u009a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u000101H\u0017J\u0012\u0010\u009d\u0001\u001a\u00020]2\u0007\u0010\u0095\u0001\u001a\u00020\u001dH\u0004J\u001e\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u0001012\f\u0010\u0094\u0001\u001a\u0007\u0012\u0002\b\u00030\u008a\u0001H\u0016J\u001b\u0010 \u0001\u001a\u00020\u00152\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010¡\u0001\u001a\u00030¢\u0001J%\u0010£\u0001\u001a\u00020\u0015\"\t\b\u0000\u0010\u0080\u0001*\u00020\u00112\u000f\u0010\u0081\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0080\u00010\u0082\u0001H\u0004J!\u0010¤\u0001\u001a\u00020\u00152\f\u0010\u0086\u0001\u001a\u0007\u0012\u0002\b\u00030\u0087\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\t\u0010¥\u0001\u001a\u00020RH\u0014J\t\u0010¦\u0001\u001a\u00020RH$J\u0007\u0010§\u0001\u001a\u00020\u0015J\u0011\u0010¨\u0001\u001a\u00020\u00152\u0006\u0010O\u001a\u00020PH\u0004J\u0007\u0010©\u0001\u001a\u00020RJb\u0010ª\u0001\u001a\u00030«\u00012\b\u0010¬\u0001\u001a\u00030\u00ad\u00012\b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010®\u0001\u001a\u00030¯\u00012\b\u0010°\u0001\u001a\u00030±\u00012\b\u0010¡\u0001\u001a\u00030¢\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010²\u0001\u001a\u00030³\u00012\b\u0010´\u0001\u001a\u00030³\u00012\b\u0010µ\u0001\u001a\u00030³\u0001H\u0016J\u0013\u0010¶\u0001\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0004J\t\u0010·\u0001\u001a\u00020RH\u0004J-\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010]2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010»\u00012\b\u0010¼\u0001\u001a\u00030½\u0001H\u0014J!\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010]2\b\u0010¼\u0001\u001a\u00030½\u0001H\u0014J\u0011\u0010¾\u0001\u001a\u00020R2\u0006\u0010'\u001a\u00020\nH\u0014J\t\u0010¿\u0001\u001a\u00020RH\u0014J\u0019\u0010\u00c0\u0001\u001a\u00020P2\u0007\u0010\u00c1\u0001\u001a\u00020\u00112\u0007\u0010\u00c2\u0001\u001a\u00020\u0015J\u0019\u0010\u00c3\u0001\u001a\u00020R2\u0006\u0010[\u001a\u00020\u00192\u0006\u0010_\u001a\u00020WH\u0004J\t\u0010\u00c4\u0001\u001a\u00020\u0015H\u0014J)\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u00c6\u00012\u0006\u0010O\u001a\u00020P2\b\u0010\u00c7\u0001\u001a\u00030±\u00012\t\b\u0002\u0010\u00c8\u0001\u001a\u00020\u0015H\u0007J\u0012\u0010\u00c9\u0001\u001a\u0005\u0018\u00010\u00c6\u00012\u0006\u0010O\u001a\u00020PJ\t\u0010\u00ca\u0001\u001a\u00020\u0015H\u0014J\u0011\u0010\u00cb\u0001\u001a\u00020R2\u0006\u0010[\u001a\u00020\u0019H\u0016J\u0007\u0010\u00cc\u0001\u001a\u00020RJ\u0007\u0010\u00cd\u0001\u001a\u00020RJ\u0007\u0010\u00ce\u0001\u001a\u00020RR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u0014\u0010#\u001a\u00020$X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020)8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u0007X\u0094\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u000202018TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0013R\u000e\u00104\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010:\u001a\u0002092\u0006\u00108\u001a\u0002098F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010?\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010@\u001a\u00020\u0015X\u0094D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0017R\u0014\u0010B\u001a\u00020\u0015X\u0094D¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0017R\u0014\u0010D\u001a\u00020\u0015X\u0094D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0017R\u0014\u0010F\u001a\u00020GX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u00d0\u0001" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity;", "Lnet/ndrei/teslacorelib/render/IHudInfoProvider;", "Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;", "Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;", "entityTypeId", "", "(I)V", "addonItems", "Lnet/minecraftforge/items/ItemStackHandler;", "getAddonItems", "()Lnet/minecraftforge/items/ItemStackHandler;", "setAddonItems", "(Lnet/minecraftforge/items/ItemStackHandler;)V", "addons", "", "Lnet/ndrei/teslacorelib/items/BaseAddon;", "getAddons", "()Ljava/util/List;", "allowRedstoneControl", "", "getAllowRedstoneControl", "()Z", "colorForFluidInventory", "Lnet/minecraft/item/EnumDyeColor;", "getColorForFluidInventory", "()Lnet/minecraft/item/EnumDyeColor;", "facing", "Lnet/minecraft/util/EnumFacing;", "getFacing", "()Lnet/minecraft/util/EnumFacing;", "fakeSyncTarget", "net/ndrei/teslacorelib/tileentities/SidedTileEntity$fakeSyncTarget$1", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity$fakeSyncTarget$1;", "fluidHandler", "Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;", "getFluidHandler", "()Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;", "fluidItems", "fluidItemsBoundingBox", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "getFluidItemsBoundingBox", "()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "fluidItemsColorIndex", "getFluidItemsColorIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "hudLines", "", "Lnet/ndrei/teslacorelib/render/HudInfoLine;", "getHudLines", "isProcessingCapAddons", "itemHandler", "Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;", "paused", "value", "Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "redstoneControl", "getRedstoneControl", "()Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;", "setRedstoneControl", "(Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine$RedstoneControl;)V", "redstoneSetting", "showPauseDrawerPiece", "getShowPauseDrawerPiece", "showRedstoneControlPiece", "getShowRedstoneControlPiece", "showSideConfiguratorPiece", "getShowSideConfiguratorPiece", "sideConfig", "Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "getSideConfig", "()Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "supportedAddonColumns", "getSupportedAddonColumns", "()I", "wasPickedUpInItemStack", "acceptsFluidItem", "stack", "Lnet/minecraft/item/ItemStack;", "addFluidItemsBackground", "", "pieces", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "box", "addFluidTank", "Lnet/minecraftforge/fluids/IFluidTank;", "filter", "Lnet/minecraftforge/fluids/Fluid;", "capacity", "color", "name", "", "boundingBox", "tank", "outputOnly", "addInventory", "handler", "Lnet/minecraftforge/items/IItemHandler;", "addInventoryToStorage", "storageKey", "addSimpleFluidTank", "guiLeft", "guiTop", "tankType", "Lnet/ndrei/teslacorelib/inventory/FluidTankType;", "externalFillFilter", "Lkotlin/Function1;", "Lnet/minecraftforge/fluids/FluidStack;", "externalDrainFilter", "addSimpleInventory", "Lnet/minecraftforge/items/IItemHandlerModifiable;", "stacks", "displayName", "inputFilter", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "slot", "outputFilter", "lockable", "colorIndex", "(ILjava/lang/String;Lnet/minecraft/item/EnumDyeColor;Ljava/lang/String;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLjava/lang/Integer;)Lnet/minecraftforge/items/IItemHandlerModifiable;", "canBePaused", "createAddonsInventory", "discardUsedFluidItem", "ensureFluidItems", "getAddon", "T", "addonClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lnet/ndrei/teslacorelib/items/BaseAddon;", "getAddonStack", "getCapability", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;", "getContainer", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "id", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "getDefaultFluidSyncLevel", "Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;", "getDefaultItemsSyncLevel", "getGuiContainer", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "getGuiContainerPieces", "container", "face", "getInventory", "Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;", "getInventoryLockState", "(Lnet/minecraft/item/EnumDyeColor;)Ljava/lang/Boolean;", "getRenderers", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "Lnet/minecraft/tileentity/TileEntity;", "getSideDirection", "getSlots", "Lnet/minecraft/inventory/Slot;", "handleBucket", "hand", "Lnet/minecraft/util/EnumHand;", "hasAddon", "hasCapability", "initializeInventories", "innerUpdate", "isPaused", "isValidAddonItem", "onBlockBroken", "onWrenchUse", "Lnet/minecraft/util/EnumActionResult;", "wrench", "Lnet/ndrei/teslacorelib/items/TeslaWrench;", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "hitX", "", "hitY", "hitZ", "orientFacing", "processBlockBroken", "processClientMessage", "Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;", "messageType", "Lnet/minecraft/entity/player/EntityPlayerMP;", "compound", "Lnet/minecraft/nbt/NBTTagCompound;", "processFluidItems", "processImmediateInventories", "removeAddon", "addon", "drop", "removeFluidTank", "shouldAddFluidItemsInventory", "spawnItem", "Lnet/minecraft/entity/item/EntityItem;", "spawnPos", "forced", "spawnItemFromFrontSide", "supportsAddons", "toggleInventoryLock", "togglePause", "toggleRedstoneControl", "update", "Companion", "tesla-core-lib" })
public abstract class SidedTileEntity extends SyncTileEntity implements IHudInfoProvider, IGuiContainerProvider, ITeslaWrenchHandler, IRedstoneControlledMachine
{
    @NotNull
    private final SidedItemHandlerConfig sideConfig;
    private final SidedItemHandler itemHandler;
    @NotNull
    private final SidedFluidHandler fluidHandler;
    private ItemStackHandler fluidItems;
    @Nullable
    private ItemStackHandler addonItems;
    private boolean wasPickedUpInItemStack;
    private boolean paused;
    private RedstoneControl redstoneSetting;
    private final SidedTileEntity$fakeSyncTarget.SidedTileEntity$fakeSyncTarget$1 fakeSyncTarget;
    @Nullable
    private final Integer fluidItemsColorIndex;
    private boolean isProcessingCapAddons;
    private final boolean showPauseDrawerPiece = true;
    private final boolean showSideConfiguratorPiece = true;
    private final boolean showRedstoneControlPiece = true;
    @NotNull
    protected static final String SYNC_SIDE_CONFIG = "side_config";
    @NotNull
    protected static final String SYNC_FLUIDS = "fluids";
    @NotNull
    protected static final String SYNC_FLUID_ITEMS = "fluidItems";
    @NotNull
    protected static final String SYNC_REDSTONE_CONTROL = "redstone";
    @NotNull
    protected static final String SYNC_IS_PAUSED = "paused";
    public static final Companion Companion;
    
    @NotNull
    protected final SidedItemHandlerConfig getSideConfig() {
        return this.sideConfig;
    }
    
    @NotNull
    protected final SidedFluidHandler getFluidHandler() {
        return this.fluidHandler;
    }
    
    @Nullable
    protected final ItemStackHandler getAddonItems() {
        return this.addonItems;
    }
    
    protected final void setAddonItems(@Nullable final ItemStackHandler <set-?>) {
        this.addonItems = <set-?>;
    }
    
    @NotNull
    protected SyncProviderLevel getDefaultFluidSyncLevel() {
        return SyncProviderLevel.GUI;
    }
    
    @NotNull
    protected SyncProviderLevel getDefaultItemsSyncLevel() {
        return SyncProviderLevel.GUI;
    }
    
    protected void initializeInventories() {
        this.createAddonsInventory();
    }
    
    @NotNull
    protected final IItemHandlerModifiable addSimpleInventory(final int stacks, @NotNull final String storageKey, @NotNull final EnumDyeColor color, @NotNull final String displayName, @NotNull final BoundingRectangle boundingBox, @Nullable final Function2<? super ItemStack, ? super Integer, Boolean> inputFilter, @Nullable final Function2<? super ItemStack, ? super Integer, Boolean> outputFilter, final boolean lockable, @Nullable final Integer colorIndex) {
        Intrinsics.checkParameterIsNotNull((Object)storageKey, "storageKey");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)displayName, "displayName");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        SyncItemHandler syncItemHandler;
        if (lockable) {
            syncItemHandler = new LockableItemHandler(stacks);
        }
        else {
            if (lockable) {
                throw new NoWhenBranchMatchedException();
            }
            syncItemHandler = new SyncItemHandler(stacks);
        }
        final SyncItemHandler handler = syncItemHandler;
        this.addInventory((IItemHandler)new SidedTileEntity$addSimpleInventory.SidedTileEntity$addSimpleInventory$1((Function2)inputFilter, (Function2)outputFilter, handler, color, displayName, colorIndex, boundingBox, (IItemHandler)handler, color, displayName, colorIndex, boundingBox));
        this.addInventoryToStorage(handler, storageKey);
        return (IItemHandlerModifiable)handler;
    }
    
    protected final void addInventory(@NotNull final IItemHandler handler) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        this.itemHandler.addItemHandler(handler);
        if (handler instanceof ColoredItemHandler) {
            if (((ColoredItemHandler)handler).getIndex() == null) {
                this.sideConfig.addColoredInfo(((ColoredItemHandler)handler).getName(), ((ColoredItemHandler)handler).getColor(), ((ColoredItemHandler)handler).getBoundingBox());
            }
            else {
                this.sideConfig.addColoredInfo(((ColoredItemHandler)handler).getName(), ((ColoredItemHandler)handler).getColor(), ((ColoredItemHandler)handler).getBoundingBox(), ((ColoredItemHandler)handler).getIndex());
            }
        }
    }
    
    protected final void addInventoryToStorage(@NotNull final ItemStackHandler handler, @NotNull final String storageKey) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        Intrinsics.checkParameterIsNotNull((Object)storageKey, "storageKey");
        if (handler instanceof ISyncProvider) {
            ((ISyncProvider)handler).setSyncTarget((ISyncTarget)this.fakeSyncTarget, storageKey);
        }
        this.registerSyncTagPart(storageKey, (INBTSerializable<NBTTagCompound>)handler, this.getDefaultItemsSyncLevel());
    }
    
    @Nullable
    public Boolean getInventoryLockState(@NotNull final EnumDyeColor color) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "color"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iconst_0       
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    12: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //    15: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_3       
        //    22: nop            
        //    23: aload_3         /* $receiver$iv */
        //    24: astore          4
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: aload_3         /* $receiver$iv */
        //    31: bipush          10
        //    33: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    36: invokespecial   java/util/ArrayList.<init>:(I)V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: aload           $receiver$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            105
        //    63: aload           6
        //    65: checkcast       Lkotlin/collections/IntIterator;
        //    68: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    71: istore          item$iv$iv
        //    73: aload           destination$iv$iv
        //    75: iload           item$iv$iv
        //    77: istore          8
        //    79: astore          12
        //    81: aload_0         /* this */
        //    82: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    85: iload           it
        //    87: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //    90: astore          13
        //    92: aload           12
        //    94: aload           13
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            53
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore_3       
        //   114: nop            
        //   115: aload_3         /* $receiver$iv */
        //   116: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   121: astore          4
        //   123: aload           4
        //   125: invokeinterface java/util/Iterator.hasNext:()Z
        //   130: ifeq            182
        //   133: aload           4
        //   135: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   140: astore          element$iv
        //   142: aload           element$iv
        //   144: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //   147: astore          it
        //   149: aload           it
        //   151: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   154: ifeq            173
        //   157: aload           it
        //   159: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   162: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //   165: aload_1         /* color */
        //   166: if_acmpne       173
        //   169: iconst_1       
        //   170: goto            174
        //   173: iconst_0       
        //   174: ifeq            123
        //   177: aload           element$iv
        //   179: goto            183
        //   182: aconst_null    
        //   183: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //   186: astore_2        /* inventory */
        //   187: aload_2         /* inventory */
        //   188: ifnull          224
        //   191: aload_2         /* inventory */
        //   192: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   195: ifeq            224
        //   198: aload_2         /* inventory */
        //   199: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   202: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getInnerHandler:()Lnet/minecraftforge/items/IItemHandler;
        //   205: astore_3        /* inner */
        //   206: aload_3         /* inner */
        //   207: instanceof      Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   210: ifeq            224
        //   213: aload_3         /* inner */
        //   214: checkcast       Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   217: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getLocked:()Z
        //   220: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   223: areturn        
        //   224: aconst_null    
        //   225: areturn        
        //    StackMapTable: 00 08 FF 00 35 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 33 FF 00 11 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 31 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 41 00 00 40 01 FF 00 07 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 40 07 01 C6 FF 00 28 00 07 07 00 02 07 01 B1 07 01 41 07 01 C6 07 01 B3 07 01 C6 07 01 C6 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public void toggleInventoryLock(@NotNull final EnumDyeColor color) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "color"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iconst_0       
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    12: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //    15: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_3       
        //    22: nop            
        //    23: aload_3         /* $receiver$iv */
        //    24: astore          4
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: aload_3         /* $receiver$iv */
        //    31: bipush          10
        //    33: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    36: invokespecial   java/util/ArrayList.<init>:(I)V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: aload           $receiver$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            105
        //    63: aload           6
        //    65: checkcast       Lkotlin/collections/IntIterator;
        //    68: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    71: istore          item$iv$iv
        //    73: aload           destination$iv$iv
        //    75: iload           item$iv$iv
        //    77: istore          8
        //    79: astore          12
        //    81: aload_0         /* this */
        //    82: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    85: iload           it
        //    87: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //    90: astore          13
        //    92: aload           12
        //    94: aload           13
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            53
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore_3       
        //   114: nop            
        //   115: aload_3         /* $receiver$iv */
        //   116: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   121: astore          4
        //   123: aload           4
        //   125: invokeinterface java/util/Iterator.hasNext:()Z
        //   130: ifeq            182
        //   133: aload           4
        //   135: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   140: astore          element$iv
        //   142: aload           element$iv
        //   144: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //   147: astore          it
        //   149: aload           it
        //   151: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   154: ifeq            173
        //   157: aload           it
        //   159: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   162: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //   165: aload_1         /* color */
        //   166: if_acmpne       173
        //   169: iconst_1       
        //   170: goto            174
        //   173: iconst_0       
        //   174: ifeq            123
        //   177: aload           element$iv
        //   179: goto            183
        //   182: aconst_null    
        //   183: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //   186: astore_2        /* inventory */
        //   187: aload_2         /* inventory */
        //   188: ifnull          271
        //   191: aload_2         /* inventory */
        //   192: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   195: ifeq            271
        //   198: aload_2         /* inventory */
        //   199: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   202: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getInnerHandler:()Lnet/minecraftforge/items/IItemHandler;
        //   205: astore_3        /* inner */
        //   206: aload_3         /* inner */
        //   207: instanceof      Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   210: ifeq            271
        //   213: aload_3         /* inner */
        //   214: checkcast       Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   217: aload_3         /* inner */
        //   218: checkcast       Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   221: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.getLocked:()Z
        //   224: ifne            231
        //   227: iconst_1       
        //   228: goto            232
        //   231: iconst_0       
        //   232: invokevirtual   net/ndrei/teslacorelib/inventory/LockableItemHandler.setLocked:(Z)V
        //   235: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //   238: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.isClientSide:()Z
        //   241: ifeq            271
        //   244: aload_0         /* this */
        //   245: ldc_w           "TOGGLE_LOCK"
        //   248: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.setupSpecialNBTMessage:(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;
        //   251: astore          message
        //   253: aload           message
        //   255: ldc_w           "color"
        //   258: aload_1         /* color */
        //   259: invokevirtual   net/minecraft/item/EnumDyeColor.func_176765_a:()I
        //   262: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74768_a:(Ljava/lang/String;I)V
        //   265: aload_0         /* this */
        //   266: aload           message
        //   268: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.sendToServer:(Lnet/minecraft/nbt/NBTTagCompound;)V
        //   271: return         
        //    StackMapTable: 00 0A FF 00 35 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 33 FF 00 11 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 31 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 41 00 00 40 01 FF 00 07 00 07 07 00 02 07 01 B1 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 40 07 01 C6 FF 00 2F 00 07 07 00 02 07 01 B1 07 01 41 07 01 41 07 01 B3 07 01 C6 07 01 C6 00 01 07 01 35 FF 00 00 00 07 07 00 02 07 01 B1 07 01 41 07 01 41 07 01 B3 07 01 C6 07 01 C6 00 02 07 01 35 01 FF 00 26 00 07 07 00 02 07 01 B1 07 01 41 07 01 C6 07 01 C6 07 01 C6 07 01 C6 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected void processImmediateInventories() {
        if (this.fluidItems != null) {
            final ItemStackHandler fluidItems = this.fluidItems;
            if (fluidItems == null) {
                Intrinsics.throwNpe();
            }
            this.processFluidItems(fluidItems);
        }
    }
    
    @Nullable
    protected final ColoredItemHandler getInventory(@NotNull final EnumDyeColor color) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "color"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iconst_0       
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    12: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //    15: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2       
        //    22: nop            
        //    23: aload_2         /* $receiver$iv */
        //    24: astore_3       
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $receiver$iv */
        //    30: bipush          10
        //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: aload_3         /* $receiver$iv$iv */
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          5
        //    51: aload           5
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            103
        //    61: aload           5
        //    63: checkcast       Lkotlin/collections/IntIterator;
        //    66: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    69: istore          item$iv$iv
        //    71: aload           destination$iv$iv
        //    73: iload           item$iv$iv
        //    75: istore          7
        //    77: astore          11
        //    79: aload_0         /* this */
        //    80: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    83: iload           it
        //    85: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //    88: astore          12
        //    90: aload           11
        //    92: aload           12
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            51
        //   103: aload           destination$iv$iv
        //   105: checkcast       Ljava/util/List;
        //   108: checkcast       Ljava/lang/Iterable;
        //   111: astore_2       
        //   112: nop            
        //   113: aload_2         /* $receiver$iv */
        //   114: astore_3       
        //   115: new             Ljava/util/ArrayList;
        //   118: dup            
        //   119: invokespecial   java/util/ArrayList.<init>:()V
        //   122: checkcast       Ljava/util/Collection;
        //   125: astore          destination$iv$iv
        //   127: aload_3         /* $receiver$iv$iv */
        //   128: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   133: astore          5
        //   135: aload           5
        //   137: invokeinterface java/util/Iterator.hasNext:()Z
        //   142: ifeq            175
        //   145: aload           5
        //   147: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   152: astore          element$iv$iv
        //   154: aload           element$iv$iv
        //   156: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   159: ifeq            135
        //   162: aload           destination$iv$iv
        //   164: aload           element$iv$iv
        //   166: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   171: pop            
        //   172: goto            135
        //   175: aload           destination$iv$iv
        //   177: checkcast       Ljava/util/List;
        //   180: checkcast       Ljava/lang/Iterable;
        //   183: astore_2       
        //   184: nop            
        //   185: aload_2         /* $receiver$iv */
        //   186: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   191: astore_3       
        //   192: aload_3        
        //   193: invokeinterface java/util/Iterator.hasNext:()Z
        //   198: ifeq            238
        //   201: aload_3        
        //   202: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   207: astore          element$iv
        //   209: aload           element$iv
        //   211: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   214: astore          it
        //   216: aload           it
        //   218: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //   221: aload_1         /* color */
        //   222: if_acmpne       229
        //   225: iconst_1       
        //   226: goto            230
        //   229: iconst_0       
        //   230: ifeq            192
        //   233: aload           element$iv
        //   235: goto            239
        //   238: aconst_null    
        //   239: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //   242: areturn        
        //    StackMapTable: 00 09 FF 00 33 00 06 07 00 02 07 01 B1 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 33 1F 27 FF 00 10 00 06 07 00 02 07 01 B1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 24 00 06 07 00 02 07 01 B1 07 01 A0 07 01 B3 07 01 C6 07 01 6A 00 00 40 01 FF 00 07 00 06 07 00 02 07 01 B1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 40 07 01 C6
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void createAddonsInventory() {
        if (this.supportsAddons()) {
            this.addonItems = (ItemStackHandler)new SidedTileEntity$createAddonsInventory.SidedTileEntity$createAddonsInventory$1(this, this.getSupportedAddonColumns() * 4);
            final ItemStackHandler addonItems = this.addonItems;
            if (addonItems == null) {
                Intrinsics.throwNpe();
            }
            this.addInventory((IItemHandler)new SidedTileEntity$createAddonsInventory.SidedTileEntity$createAddonsInventory$2(this, (IItemHandler)addonItems, EnumDyeColor.BLACK, "Addons", BoundingRectangle.Companion.getEMPTY()));
            final String key = "addonItems";
            final ItemStackHandler addonItems2 = this.addonItems;
            if (addonItems2 == null) {
                Intrinsics.throwNpe();
            }
            this.registerSyncTagPart(key, (INBTSerializable<NBTTagCompound>)addonItems2, this.getDefaultItemsSyncLevel());
        }
    }
    
    protected boolean supportsAddons() {
        return true;
    }
    
    protected int getSupportedAddonColumns() {
        return 1;
    }
    
    @Nullable
    protected final <T extends BaseAddon> T getAddon(@Nullable final Class<T> addonClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //     4: ifnull          404
        //     7: aload_1         /* addonClass */
        //     8: ifnull          404
        //    11: iconst_0       
        //    12: aload_0         /* this */
        //    13: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    16: dup            
        //    17: ifnonnull       23
        //    20: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    23: invokevirtual   net/minecraftforge/items/ItemStackHandler.getSlots:()I
        //    26: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore_3       
        //    33: nop            
        //    34: aload_3         /* $receiver$iv */
        //    35: astore          4
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $receiver$iv */
        //    42: bipush          10
        //    44: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: aload           $receiver$iv$iv
        //    57: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    62: astore          6
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.hasNext:()Z
        //    71: ifeq            123
        //    74: aload           6
        //    76: checkcast       Lkotlin/collections/IntIterator;
        //    79: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    82: istore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: iload           item$iv$iv
        //    88: istore          8
        //    90: astore          12
        //    92: aload_0         /* this */
        //    93: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    96: dup            
        //    97: ifnonnull       103
        //   100: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   103: iload           it
        //   105: invokevirtual   net/minecraftforge/items/ItemStackHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //   108: astore          13
        //   110: aload           12
        //   112: aload           13
        //   114: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   119: pop            
        //   120: goto            64
        //   123: aload           destination$iv$iv
        //   125: checkcast       Ljava/util/List;
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore_3       
        //   132: nop            
        //   133: aload_3         /* $receiver$iv */
        //   134: astore          4
        //   136: new             Ljava/util/ArrayList;
        //   139: dup            
        //   140: invokespecial   java/util/ArrayList.<init>:()V
        //   143: checkcast       Ljava/util/Collection;
        //   146: astore          destination$iv$iv
        //   148: aload           $receiver$iv$iv
        //   150: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   155: astore          6
        //   157: aload           6
        //   159: invokeinterface java/util/Iterator.hasNext:()Z
        //   164: ifeq            211
        //   167: aload           6
        //   169: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   174: astore          element$iv$iv
        //   176: aload           element$iv$iv
        //   178: checkcast       Lnet/minecraft/item/ItemStack;
        //   181: astore          it
        //   183: aload           it
        //   185: dup            
        //   186: ldc_w           "it"
        //   189: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   192: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   195: ifne            157
        //   198: aload           destination$iv$iv
        //   200: aload           element$iv$iv
        //   202: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   207: pop            
        //   208: goto            157
        //   211: aload           destination$iv$iv
        //   213: checkcast       Ljava/util/List;
        //   216: checkcast       Ljava/lang/Iterable;
        //   219: astore_3       
        //   220: nop            
        //   221: aload_3         /* $receiver$iv */
        //   222: astore          4
        //   224: new             Ljava/util/ArrayList;
        //   227: dup            
        //   228: aload_3         /* $receiver$iv */
        //   229: bipush          10
        //   231: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   234: invokespecial   java/util/ArrayList.<init>:(I)V
        //   237: checkcast       Ljava/util/Collection;
        //   240: astore          destination$iv$iv
        //   242: aload           $receiver$iv$iv
        //   244: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   249: astore          6
        //   251: aload           6
        //   253: invokeinterface java/util/Iterator.hasNext:()Z
        //   258: ifeq            308
        //   261: aload           6
        //   263: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   268: astore          item$iv$iv
        //   270: aload           destination$iv$iv
        //   272: aload           item$iv$iv
        //   274: checkcast       Lnet/minecraft/item/ItemStack;
        //   277: astore          8
        //   279: astore          12
        //   281: aload           it
        //   283: dup            
        //   284: ldc_w           "it"
        //   287: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   290: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //   293: astore          13
        //   295: aload           12
        //   297: aload           13
        //   299: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   304: pop            
        //   305: goto            251
        //   308: aload           destination$iv$iv
        //   310: checkcast       Ljava/util/List;
        //   313: checkcast       Ljava/lang/Iterable;
        //   316: astore_3       
        //   317: nop            
        //   318: aload_3         /* $receiver$iv */
        //   319: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   324: astore          4
        //   326: aload           4
        //   328: invokeinterface java/util/Iterator.hasNext:()Z
        //   333: ifeq            369
        //   336: aload           4
        //   338: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   343: astore          element$iv
        //   345: aload           element$iv
        //   347: checkcast       Lnet/minecraft/item/Item;
        //   350: astore          it
        //   352: aload_1         /* addonClass */
        //   353: aload           it
        //   355: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   358: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //   361: ifeq            326
        //   364: aload           element$iv
        //   366: goto            370
        //   369: aconst_null    
        //   370: checkcast       Lnet/minecraft/item/Item;
        //   373: dup            
        //   374: ifnull          380
        //   377: goto            383
        //   380: pop            
        //   381: aconst_null    
        //   382: areturn        
        //   383: astore_2        /* addon */
        //   384: aload_2         /* addon */
        //   385: dup            
        //   386: ifnonnull       400
        //   389: new             Lkotlin/TypeCastException;
        //   392: dup            
        //   393: ldc_w           "null cannot be cast to non-null type T"
        //   396: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   399: athrow         
        //   400: checkcast       Lnet/ndrei/teslacorelib/items/BaseAddon;
        //   403: areturn        
        //   404: aconst_null    
        //   405: areturn        
        //    Signature:
        //  <T:Lnet/ndrei/teslacorelib/items/BaseAddon;>(Ljava/lang/Class<TT;>;)TT;
        //    StackMapTable: 00 0F FF 00 17 00 02 07 00 02 07 02 33 00 02 01 07 01 49 FF 00 28 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 FF 00 26 00 0D 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 01 01 00 00 00 07 01 AB 00 01 07 01 49 FF 00 13 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 21 35 27 38 FF 00 11 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 2A 40 07 01 C6 49 07 02 48 42 07 02 48 FF 00 10 00 07 07 00 02 07 02 33 07 02 48 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 01 07 02 48 FF 00 03 00 02 07 00 02 07 02 33 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected final <T extends BaseAddon> ItemStack getAddonStack(@Nullable final Class<T> addonClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //     4: ifnull          235
        //     7: aload_1         /* addonClass */
        //     8: ifnull          235
        //    11: iconst_0       
        //    12: aload_0         /* this */
        //    13: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    16: dup            
        //    17: ifnonnull       23
        //    20: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    23: invokevirtual   net/minecraftforge/items/ItemStackHandler.getSlots:()I
        //    26: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore_3       
        //    33: nop            
        //    34: aload_3         /* $receiver$iv */
        //    35: astore          4
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $receiver$iv */
        //    42: bipush          10
        //    44: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: aload           $receiver$iv$iv
        //    57: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    62: astore          6
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.hasNext:()Z
        //    71: ifeq            123
        //    74: aload           6
        //    76: checkcast       Lkotlin/collections/IntIterator;
        //    79: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    82: istore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: iload           item$iv$iv
        //    88: istore          8
        //    90: astore          12
        //    92: aload_0         /* this */
        //    93: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    96: dup            
        //    97: ifnonnull       103
        //   100: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   103: iload           it
        //   105: invokevirtual   net/minecraftforge/items/ItemStackHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //   108: astore          13
        //   110: aload           12
        //   112: aload           13
        //   114: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   119: pop            
        //   120: goto            64
        //   123: aload           destination$iv$iv
        //   125: checkcast       Ljava/util/List;
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore_3       
        //   132: nop            
        //   133: aload_3         /* $receiver$iv */
        //   134: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   139: astore          4
        //   141: aload           4
        //   143: invokeinterface java/util/Iterator.hasNext:()Z
        //   148: ifeq            210
        //   151: aload           4
        //   153: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   158: astore          element$iv
        //   160: aload           element$iv
        //   162: checkcast       Lnet/minecraft/item/ItemStack;
        //   165: astore          it
        //   167: aload           it
        //   169: dup            
        //   170: ldc_w           "it"
        //   173: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   179: ifne            201
        //   182: aload_1         /* addonClass */
        //   183: aload           it
        //   185: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //   188: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   191: invokevirtual   java/lang/Class.isAssignableFrom:(Ljava/lang/Class;)Z
        //   194: ifeq            201
        //   197: iconst_1       
        //   198: goto            202
        //   201: iconst_0       
        //   202: ifeq            141
        //   205: aload           element$iv
        //   207: goto            211
        //   210: aconst_null    
        //   211: checkcast       Lnet/minecraft/item/ItemStack;
        //   214: astore_2        /* addon */
        //   215: aload_2         /* addon */
        //   216: dup            
        //   217: ifnull          223
        //   220: goto            234
        //   223: pop            
        //   224: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   227: dup            
        //   228: ldc_w           "ItemStack.EMPTY"
        //   231: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   234: areturn        
        //   235: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   238: dup            
        //   239: ldc_w           "ItemStack.EMPTY"
        //   242: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   245: areturn        
        //    Signature:
        //  <T:Lnet/ndrei/teslacorelib/items/BaseAddon;>(Ljava/lang/Class<TT;>;)Lnet/minecraft/item/ItemStack;
        //    StackMapTable: 00 0C FF 00 17 00 02 07 00 02 07 02 33 00 02 01 07 01 49 FF 00 28 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 FF 00 26 00 0D 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 01 01 00 00 00 07 01 AB 00 01 07 01 49 FF 00 13 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 FF 00 11 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 3B 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 B3 07 01 C6 07 02 3B 00 00 40 01 FF 00 07 00 07 07 00 02 07 02 33 00 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 40 07 01 C6 FF 00 0B 00 07 07 00 02 07 02 33 07 02 3B 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 01 07 02 3B 4A 07 02 3B FF 00 00 00 02 07 00 02 07 02 33 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected final <T extends BaseAddon> boolean hasAddon(@NotNull final Class<T> addonClass) {
        Intrinsics.checkParameterIsNotNull((Object)addonClass, "addonClass");
        return this.getAddon(addonClass) != null;
    }
    
    @NotNull
    public final List<BaseAddon> getAddons() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/util/ArrayList.<init>:()V
        //     7: checkcast       Ljava/util/List;
        //    10: astore_1        /* list */
        //    11: aload_0         /* this */
        //    12: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    15: ifnull          409
        //    18: aload_1         /* list */
        //    19: checkcast       Ljava/util/Collection;
        //    22: astore_2       
        //    23: iconst_0       
        //    24: aload_0         /* this */
        //    25: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    28: dup            
        //    29: ifnonnull       35
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    35: invokevirtual   net/minecraftforge/items/ItemStackHandler.getSlots:()I
        //    38: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore_3       
        //    45: nop            
        //    46: aload_3         /* $receiver$iv */
        //    47: astore          4
        //    49: new             Ljava/util/ArrayList;
        //    52: dup            
        //    53: aload_3         /* $receiver$iv */
        //    54: bipush          10
        //    56: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    59: invokespecial   java/util/ArrayList.<init>:(I)V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: aload           $receiver$iv$iv
        //    69: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    74: astore          6
        //    76: aload           6
        //    78: invokeinterface java/util/Iterator.hasNext:()Z
        //    83: ifeq            135
        //    86: aload           6
        //    88: checkcast       Lkotlin/collections/IntIterator;
        //    91: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    94: istore          item$iv$iv
        //    96: aload           destination$iv$iv
        //    98: iload           item$iv$iv
        //   100: istore          8
        //   102: astore          12
        //   104: aload_0         /* this */
        //   105: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //   108: dup            
        //   109: ifnonnull       115
        //   112: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   115: iload           it
        //   117: invokevirtual   net/minecraftforge/items/ItemStackHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //   120: astore          13
        //   122: aload           12
        //   124: aload           13
        //   126: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   131: pop            
        //   132: goto            76
        //   135: aload           destination$iv$iv
        //   137: checkcast       Ljava/util/List;
        //   140: checkcast       Ljava/lang/Iterable;
        //   143: astore_3       
        //   144: nop            
        //   145: aload_3         /* $receiver$iv */
        //   146: astore          4
        //   148: new             Ljava/util/ArrayList;
        //   151: dup            
        //   152: invokespecial   java/util/ArrayList.<init>:()V
        //   155: checkcast       Ljava/util/Collection;
        //   158: astore          destination$iv$iv
        //   160: aload           $receiver$iv$iv
        //   162: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   167: astore          6
        //   169: aload           6
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            223
        //   179: aload           6
        //   181: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   186: astore          element$iv$iv
        //   188: aload           element$iv$iv
        //   190: checkcast       Lnet/minecraft/item/ItemStack;
        //   193: astore          it
        //   195: aload           it
        //   197: dup            
        //   198: ldc_w           "it"
        //   201: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   204: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   207: ifne            169
        //   210: aload           destination$iv$iv
        //   212: aload           element$iv$iv
        //   214: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   219: pop            
        //   220: goto            169
        //   223: aload           destination$iv$iv
        //   225: checkcast       Ljava/util/List;
        //   228: checkcast       Ljava/lang/Iterable;
        //   231: astore_3       
        //   232: nop            
        //   233: aload_3         /* $receiver$iv */
        //   234: astore          4
        //   236: new             Ljava/util/ArrayList;
        //   239: dup            
        //   240: aload_3         /* $receiver$iv */
        //   241: bipush          10
        //   243: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   246: invokespecial   java/util/ArrayList.<init>:(I)V
        //   249: checkcast       Ljava/util/Collection;
        //   252: astore          destination$iv$iv
        //   254: aload           $receiver$iv$iv
        //   256: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   261: astore          6
        //   263: aload           6
        //   265: invokeinterface java/util/Iterator.hasNext:()Z
        //   270: ifeq            320
        //   273: aload           6
        //   275: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   280: astore          item$iv$iv
        //   282: aload           destination$iv$iv
        //   284: aload           item$iv$iv
        //   286: checkcast       Lnet/minecraft/item/ItemStack;
        //   289: astore          8
        //   291: astore          12
        //   293: aload           it
        //   295: dup            
        //   296: ldc_w           "it"
        //   299: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   302: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //   305: astore          13
        //   307: aload           12
        //   309: aload           13
        //   311: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   316: pop            
        //   317: goto            263
        //   320: aload           destination$iv$iv
        //   322: checkcast       Ljava/util/List;
        //   325: checkcast       Ljava/lang/Iterable;
        //   328: astore_3       
        //   329: nop            
        //   330: aload_3         /* $receiver$iv */
        //   331: astore          4
        //   333: new             Ljava/util/ArrayList;
        //   336: dup            
        //   337: invokespecial   java/util/ArrayList.<init>:()V
        //   340: checkcast       Ljava/util/Collection;
        //   343: astore          destination$iv$iv
        //   345: aload           $receiver$iv$iv
        //   347: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   352: astore          6
        //   354: aload           6
        //   356: invokeinterface java/util/Iterator.hasNext:()Z
        //   361: ifeq            394
        //   364: aload           6
        //   366: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   371: astore          element$iv$iv
        //   373: aload           element$iv$iv
        //   375: instanceof      Lnet/ndrei/teslacorelib/items/BaseAddon;
        //   378: ifeq            354
        //   381: aload           destination$iv$iv
        //   383: aload           element$iv$iv
        //   385: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   390: pop            
        //   391: goto            354
        //   394: aload           destination$iv$iv
        //   396: checkcast       Ljava/util/List;
        //   399: checkcast       Ljava/lang/Iterable;
        //   402: astore_3       
        //   403: aload_2        
        //   404: aload_3        
        //   405: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   408: pop            
        //   409: aload_1         /* list */
        //   410: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/ndrei/teslacorelib/items/BaseAddon;>;
        //    StackMapTable: 00 0B FF 00 23 00 03 07 00 02 07 01 C4 07 01 AB 00 02 01 07 01 49 FF 00 28 00 07 07 00 02 07 01 C4 07 01 AB 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 FF 00 26 00 0D 07 00 02 07 01 C4 07 01 AB 07 01 A0 07 01 A0 07 01 AB 07 01 B3 01 01 00 00 00 07 01 AB 00 01 07 01 49 FF 00 13 00 07 07 00 02 07 01 C4 07 01 AB 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 21 35 27 38 21 27 FF 00 0E 00 02 07 00 02 07 01 C4 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected final boolean isValidAddonItem(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (!stack.func_190926_b()) {
            final Item item = stack.func_77973_b();
            if (item instanceof BaseAddon && ((BaseAddon)item).canBeAddedTo(this)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public final ItemStack removeAddon(@NotNull final BaseAddon addon, final boolean drop) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "addon"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    11: ifnull          127
        //    14: aload_0         /* this */
        //    15: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.func_145831_w:()Lnet/minecraft/world/World;
        //    18: getfield        net/minecraft/world/World.field_72995_K:Z
        //    21: ifne            127
        //    24: iconst_0       
        //    25: istore_3       
        //    26: aload_0         /* this */
        //    27: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    30: dup            
        //    31: ifnonnull       37
        //    34: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    37: invokevirtual   net/minecraftforge/items/ItemStackHandler.getSlots:()I
        //    40: istore          4
        //    42: iload_3        
        //    43: iload           4
        //    45: if_icmpge       127
        //    48: aload_0         /* this */
        //    49: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    52: dup            
        //    53: ifnonnull       59
        //    56: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    59: iload_3         /* index */
        //    60: invokevirtual   net/minecraftforge/items/ItemStackHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    63: astore          stack
        //    65: aload           stack
        //    67: dup            
        //    68: ldc_w           "stack"
        //    71: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    74: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    77: ifne            121
        //    80: aload           stack
        //    82: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //    85: aload_1         /* addon */
        //    86: if_acmpne       121
        //    89: aload_0         /* this */
        //    90: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.addonItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    93: dup            
        //    94: ifnonnull       100
        //    97: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   100: iload_3         /* index */
        //   101: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   104: invokevirtual   net/minecraftforge/items/ItemStackHandler.setStackInSlot:(ILnet/minecraft/item/ItemStack;)V
        //   107: iload_2         /* drop */
        //   108: ifeq            118
        //   111: aload_0         /* this */
        //   112: aload           stack
        //   114: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.spawnItemFromFrontSide:(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/entity/item/EntityItem;
        //   117: pop            
        //   118: aload           stack
        //   120: areturn        
        //   121: iinc            index, 1
        //   124: goto            42
        //   127: getstatic       net/minecraft/item/ItemStack.field_190927_a:Lnet/minecraft/item/ItemStack;
        //   130: dup            
        //   131: ldc_w           "ItemStack.EMPTY"
        //   134: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   137: areturn        
        //    StackMapTable: 00 07 FF 00 25 00 04 07 00 02 07 02 57 01 01 00 01 07 01 49 FC 00 04 01 50 07 01 49 FF 00 28 00 06 07 00 02 07 02 57 01 01 01 07 02 3B 00 01 07 01 49 11 02 F8 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected final IFluidTank addFluidTank(@NotNull final Fluid filter, final int capacity, @Nullable final EnumDyeColor color, @Nullable final String name, @Nullable final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        final SidedTileEntity$addFluidTank$tank.SidedTileEntity$addFluidTank$tank$1 tank = new SidedTileEntity$addFluidTank$tank.SidedTileEntity$addFluidTank$tank$1(this, capacity, capacity);
        final SidedFluidHandler fluidHandler = this.fluidHandler;
        final IFluidTank tank2 = (IFluidTank)tank;
        EnumDyeColor black = color;
        if (color == null) {
            black = EnumDyeColor.BLACK;
        }
        String name2 = name;
        if (name == null) {
            name2 = "yup, this is a thing!";
        }
        BoundingRectangle empty = boundingBox;
        if (boundingBox == null) {
            empty = BoundingRectangle.Companion.getEMPTY();
        }
        final ColoredFluidHandler colored = fluidHandler.addTank(filter, tank2, black, name2, empty);
        if (color != null && name != null && name.length() > 0 && boundingBox != null) {
            this.sideConfig.addColoredInfo(name, color, boundingBox);
        }
        return colored.getInnerTank();
    }
    
    protected final void addFluidTank(@NotNull final IFluidTank tank, @Nullable final BoundingRectangle box) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        this.fluidHandler.addTank(tank);
        if (tank instanceof ColoredFluidHandler) {
            BoundingRectangle boundingBox;
            if ((boundingBox = box) == null) {
                boundingBox = ((ColoredFluidHandler)tank).getBoundingBox();
            }
            final BoundingRectangle tankBox = boundingBox;
            if (!tankBox.isEmpty()) {
                this.sideConfig.addColoredInfo(((ColoredFluidHandler)tank).getName(), ((ColoredFluidHandler)tank).getColor(), tankBox);
            }
        }
    }
    
    protected final void addFluidTank(@NotNull final IFluidTank tank, @Nullable final EnumDyeColor color, @Nullable final String name, @Nullable final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        this.addFluidTank(tank, color, name, boundingBox, false);
    }
    
    protected final void addFluidTank(@NotNull final IFluidTank tank, @Nullable final EnumDyeColor color, @Nullable final String name, @Nullable final BoundingRectangle boundingBox, final boolean outputOnly) {
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        if (color != null && name != null && name.length() > 0 && boundingBox != null) {
            if (outputOnly) {
                this.fluidHandler.addTank((IFluidTank)new SidedTileEntity$addFluidTank.SidedTileEntity$addFluidTank$1(tank, color, name, boundingBox, tank, color, name, boundingBox));
            }
            else {
                this.fluidHandler.addTank((IFluidTank)new ColoredFluidHandler(tank, color, name, boundingBox));
            }
            this.sideConfig.addColoredInfo(name, color, boundingBox);
        }
        else {
            this.fluidHandler.addTank(tank);
        }
    }
    
    @NotNull
    protected final IFluidTank addSimpleFluidTank(final int capacity, @NotNull final String name, @NotNull final EnumDyeColor color, final int guiLeft, final int guiTop, @NotNull final FluidTankType tankType, @Nullable final Function1<? super FluidStack, Boolean> externalFillFilter, @Nullable final Function1<? super FluidStack, Boolean> externalDrainFilter) {
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)tankType, "tankType");
        final SidedTileEntity$addSimpleFluidTank$tank.SidedTileEntity$addSimpleFluidTank$tank$1 tank = new SidedTileEntity$addSimpleFluidTank$tank.SidedTileEntity$addSimpleFluidTank$tank$1(this, capacity, capacity);
        final SidedTileEntity$addSimpleFluidTank.SidedTileEntity$addSimpleFluidTank$1 it;
        final SidedTileEntity$addSimpleFluidTank.SidedTileEntity$addSimpleFluidTank$1 sidedTileEntity$addSimpleFluidTank$1 = it = new SidedTileEntity$addSimpleFluidTank.SidedTileEntity$addSimpleFluidTank$1((Function1)externalFillFilter, (Function1)externalDrainFilter, tank, color, name, guiLeft, guiTop, (IFluidTank)tank, color, name, BoundingRectangle.Companion.fluid(guiLeft, guiTop));
        it.setTankType(tankType);
        this.addFluidTank((IFluidTank)sidedTileEntity$addSimpleFluidTank$1, null);
        return (IFluidTank)tank;
    }
    
    protected final void removeFluidTank(@NotNull final EnumDyeColor color, @NotNull final IFluidTank tank) {
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)tank, "tank");
        this.fluidHandler.removeTank(tank);
        this.sideConfig.removeColoredInfo(color);
        this.func_70296_d();
    }
    
    @Nullable
    protected final EnumDyeColor getColorForFluidInventory() {
        return EnumDyeColor.SILVER;
    }
    
    protected final void ensureFluidItems() {
        if (!this.shouldAddFluidItemsInventory()) {
            return;
        }
        if (this.fluidItems == null) {
            final EnumDyeColor color = this.getColorForFluidInventory();
            if (color != null) {
                final BoundingRectangle box = this.getFluidItemsBoundingBox();
                this.fluidItems = (ItemStackHandler)new SidedTileEntity$ensureFluidItems.SidedTileEntity$ensureFluidItems$1(this, 2);
                final EnumDyeColor enumDyeColor = color;
                final BoundingRectangle boundingRectangle = box;
                final ItemStackHandler fluidItems = this.fluidItems;
                if (fluidItems == null) {
                    Intrinsics.throwNpe();
                }
                this.addInventory((IItemHandler)new SidedTileEntity$ensureFluidItems.SidedTileEntity$ensureFluidItems$2(this, enumDyeColor, boundingRectangle, (IItemHandler)fluidItems, color, "teslacorelib:Fluid Containers", this.getFluidItemsColorIndex(), box));
                final String s = "fluidItems";
                final ItemStackHandler fluidItems2 = this.fluidItems;
                if (fluidItems2 == null) {
                    Intrinsics.throwNpe();
                }
                SyncTileEntity.registerSyncTagPart$default((SyncTileEntity)this, s, (INBTSerializable)fluidItems2, (SyncProviderLevel)null, 4, (Object)null);
            }
        }
    }
    
    protected boolean acceptsFluidItem(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.fluidHandler.acceptsFluidFrom(stack);
    }
    
    @NotNull
    protected BoundingRectangle getFluidItemsBoundingBox() {
        int x = 0;
        int y = 0;
        for (final IFluidTank tank : this.fluidHandler.getTanks()) {
            if (tank instanceof ColoredFluidHandler) {
                final BoundingRectangle box = ((ColoredFluidHandler)tank).getBoundingBox();
                x = Math.max(x, box.getRight());
                y = box.getTop();
            }
        }
        return new BoundingRectangle(x, y, FluidTankPiece.Companion.getWIDTH(), FluidTankPiece.Companion.getHEIGHT());
    }
    
    @Nullable
    protected Integer getFluidItemsColorIndex() {
        return this.fluidItemsColorIndex;
    }
    
    protected void addFluidItemsBackground(@NotNull final List<IGuiContainerPiece> pieces, @NotNull final BoundingRectangle box) {
        Intrinsics.checkParameterIsNotNull((Object)pieces, "pieces");
        Intrinsics.checkParameterIsNotNull((Object)box, "box");
        pieces.add(new BasicRenderedGuiPiece(box.getLeft(), box.getTop(), 18, 54, BasicTeslaGuiContainer.Companion.getMACHINE_BACKGROUND(), 78, 189));
    }
    
    protected boolean shouldAddFluidItemsInventory() {
        return this.fluidHandler.tankCount() != 0;
    }
    
    protected void processFluidItems(@NotNull final ItemStackHandler fluidItems) {
        Intrinsics.checkParameterIsNotNull((Object)fluidItems, "fluidItems");
        FluidextensionsKt.processInputInventory(this.fluidHandler, (IItemHandlerModifiable)fluidItems);
    }
    
    @Deprecated(message = "Replaced by a kotlin extension to IItemHandlerModifiable.", replaceWith = @ReplaceWith(imports = {}, expression = "IItemHandlerModifiable.discardUsedItem()"))
    @java.lang.Deprecated
    protected final void discardUsedFluidItem() {
        if (this.fluidItems != null) {
            final ItemStackHandler fluidItems = this.fluidItems;
            if (fluidItems == null) {
                Intrinsics.throwNpe();
            }
            final ItemStack source = fluidItems.getStackInSlot(0);
            final ItemStackHandler fluidItems2 = this.fluidItems;
            if (fluidItems2 == null) {
                Intrinsics.throwNpe();
            }
            final ItemStack result = fluidItems2.insertItem(1, source, false);
            final ItemStackHandler fluidItems3 = this.fluidItems;
            if (fluidItems3 == null) {
                Intrinsics.throwNpe();
            }
            fluidItems3.setStackInSlot(0, result);
        }
    }
    
    public final boolean handleBucket(@NotNull final EntityPlayer player, @NotNull final EnumHand hand) {
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)hand, "hand");
        final ItemStack func_184586_b;
        final ItemStack bucket = func_184586_b = player.func_184586_b(hand);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_184586_b, "bucket");
        if (!func_184586_b.func_190926_b() && bucket.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
            final ItemStackHandler handler = new ItemStackHandler(2);
            handler.setStackInSlot(0, bucket.func_77946_l());
            handler.setStackInSlot(1, ItemStack.field_190927_a);
            if (FluidextensionsKt.processInputInventory(this.fluidHandler, (IItemHandlerModifiable)handler)) {
                if (!player.field_71075_bZ.field_75098_d) {
                    final ItemStackHandler itemStackHandler = handler;
                    final ItemStack stackInSlot = handler.getStackInSlot(0);
                    Intrinsics.checkExpressionValueIsNotNull((Object)stackInSlot, "handler.getStackInSlot(0)");
                    final ItemStack result = itemStackHandler.getStackInSlot((int)(stackInSlot.func_190926_b() ? 1 : 0));
                    player.func_184611_a(hand, result);
                }
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public final EnumFacing getFacing() {
        final IBlockState func_180495_p;
        final IBlockState state = func_180495_p = this.func_145831_w().func_180495_p(this.func_174877_v());
        Intrinsics.checkExpressionValueIsNotNull((Object)func_180495_p, "state");
        if (func_180495_p.func_177230_c() instanceof OrientedBlock) {
            final Comparable func_177229_b = state.func_177229_b((IProperty)AxisAlignedBlock.Companion.getFACING());
            Intrinsics.checkExpressionValueIsNotNull((Object)func_177229_b, "state.getValue(AxisAlignedBlock.FACING)");
            return (EnumFacing)func_177229_b;
        }
        return EnumFacing.NORTH;
    }
    
    @Nullable
    @Override
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @Nullable final EntityPlayerMP player, @NotNull final NBTTagCompound compound) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "compound"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* messageType */
        //     8: dup            
        //     9: ifnonnull       16
        //    12: pop            
        //    13: goto            715
        //    16: astore          4
        //    18: aload           4
        //    20: invokevirtual   java/lang/String.hashCode:()I
        //    23: lookupswitch {
        //          1639762673: 62
        //          1700262438: 48
        //          default: 715
        //        }
        //    48: aload           4
        //    50: ldc_w           "FILL_TANK"
        //    53: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    56: ifeq            715
        //    59: goto            76
        //    62: aload           4
        //    64: ldc_w           "DRAIN_TANK"
        //    67: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    70: ifeq            715
        //    73: goto            377
        //    76: aload_2         /* player */
        //    77: ifnull          361
        //    80: aload_3         /* compound */
        //    81: ldc_w           "color"
        //    84: iconst_3       
        //    85: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_150297_b:(Ljava/lang/String;I)Z
        //    88: ifeq            104
        //    91: aload_3         /* compound */
        //    92: ldc_w           "color"
        //    95: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74762_e:(Ljava/lang/String;)I
        //    98: invokestatic    net/minecraft/item/EnumDyeColor.func_176764_b:(I)Lnet/minecraft/item/EnumDyeColor;
        //   101: goto            106
        //   104: aconst_null    
        //   105: areturn        
        //   106: astore          color
        //   108: aload_2         /* player */
        //   109: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   112: dup            
        //   113: ldc_w           "player.inventory"
        //   116: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   119: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70445_o:()Lnet/minecraft/item/ItemStack;
        //   122: astore          stack
        //   124: aload           stack
        //   126: dup            
        //   127: ldc_w           "stack"
        //   130: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   133: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   136: ifne            375
        //   139: aload_0         /* this */
        //   140: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.fluidHandler:Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;
        //   143: invokevirtual   net/ndrei/teslacorelib/inventory/SidedFluidHandler.getTanks:()[Lnet/minecraftforge/fluids/IFluidTank;
        //   146: astore          8
        //   148: nop            
        //   149: aload           $receiver$iv
        //   151: astore          9
        //   153: new             Ljava/util/ArrayList;
        //   156: dup            
        //   157: invokespecial   java/util/ArrayList.<init>:()V
        //   160: checkcast       Ljava/util/Collection;
        //   163: astore          destination$iv$iv
        //   165: aload           $receiver$iv$iv
        //   167: arraylength    
        //   168: istore          11
        //   170: iconst_0       
        //   171: istore          12
        //   173: iload           12
        //   175: iload           11
        //   177: if_icmpge       211
        //   180: aload           $receiver$iv$iv
        //   182: iload           12
        //   184: aaload         
        //   185: astore          element$iv$iv
        //   187: aload           element$iv$iv
        //   189: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   192: ifeq            205
        //   195: aload           destination$iv$iv
        //   197: aload           element$iv$iv
        //   199: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   204: pop            
        //   205: iinc            12, 1
        //   208: goto            173
        //   211: aload           destination$iv$iv
        //   213: checkcast       Ljava/util/List;
        //   216: checkcast       Ljava/lang/Iterable;
        //   219: astore          8
        //   221: nop            
        //   222: aload           $receiver$iv
        //   224: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   229: astore          9
        //   231: aload           9
        //   233: invokeinterface java/util/Iterator.hasNext:()Z
        //   238: ifeq            280
        //   241: aload           9
        //   243: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   248: astore          element$iv
        //   250: aload           element$iv
        //   252: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   255: astore          it
        //   257: aload           it
        //   259: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredFluidHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //   262: aload           color
        //   264: if_acmpne       271
        //   267: iconst_1       
        //   268: goto            272
        //   271: iconst_0       
        //   272: ifeq            231
        //   275: aload           element$iv
        //   277: goto            281
        //   280: aconst_null    
        //   281: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   284: astore          tank
        //   286: aload           tank
        //   288: ifnull          375
        //   291: aload_2         /* player */
        //   292: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   295: dup            
        //   296: ldc_w           "player.inventory"
        //   299: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   302: aload           tank
        //   304: checkcast       Lnet/minecraftforge/fluids/IFluidTank;
        //   307: aload           stack
        //   309: invokestatic    net/ndrei/teslacorelib/utils/FluidextensionsKt.fillFrom:(Lnet/minecraftforge/fluids/IFluidTank;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;
        //   312: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70437_b:(Lnet/minecraft/item/ItemStack;)V
        //   315: aload_2         /* player */
        //   316: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71135_a:Lnet/minecraft/network/NetHandlerPlayServer;
        //   319: new             Lnet/minecraft/network/play/server/SPacketSetSlot;
        //   322: dup            
        //   323: iconst_m1      
        //   324: iconst_0       
        //   325: aload_2         /* player */
        //   326: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   329: dup            
        //   330: ldc_w           "player.inventory"
        //   333: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   336: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70445_o:()Lnet/minecraft/item/ItemStack;
        //   339: invokespecial   net/minecraft/network/play/server/SPacketSetSlot.<init>:(IILnet/minecraft/item/ItemStack;)V
        //   342: checkcast       Lnet/minecraft/network/Packet;
        //   345: invokevirtual   net/minecraft/network/NetHandlerPlayServer.func_147359_a:(Lnet/minecraft/network/Packet;)V
        //   348: aload_0         /* this */
        //   349: ldc_w           "fluids"
        //   352: iconst_0       
        //   353: iconst_2       
        //   354: aconst_null    
        //   355: invokestatic    net/ndrei/teslacorelib/tileentities/SyncTileEntity.partialSync$default:(Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity;Ljava/lang/String;ZILjava/lang/Object;)V
        //   358: goto            375
        //   361: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //   364: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.getLogger:()Lorg/apache/logging/log4j/Logger;
        //   367: ldc_w           "Cannot fill a tank without a player!"
        //   370: invokeinterface org/apache/logging/log4j/Logger.error:(Ljava/lang/String;)V
        //   375: aconst_null    
        //   376: areturn        
        //   377: aload_2         /* player */
        //   378: ifnull          699
        //   381: aload_3         /* compound */
        //   382: ldc_w           "color"
        //   385: iconst_3       
        //   386: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_150297_b:(Ljava/lang/String;I)Z
        //   389: ifeq            405
        //   392: aload_3         /* compound */
        //   393: ldc_w           "color"
        //   396: invokevirtual   net/minecraft/nbt/NBTTagCompound.func_74762_e:(Ljava/lang/String;)I
        //   399: invokestatic    net/minecraft/item/EnumDyeColor.func_176764_b:(I)Lnet/minecraft/item/EnumDyeColor;
        //   402: goto            407
        //   405: aconst_null    
        //   406: areturn        
        //   407: astore          color
        //   409: aload_2         /* player */
        //   410: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   413: dup            
        //   414: ldc_w           "player.inventory"
        //   417: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   420: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70445_o:()Lnet/minecraft/item/ItemStack;
        //   423: astore          stack
        //   425: aload           stack
        //   427: dup            
        //   428: ldc_w           "stack"
        //   431: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   434: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   437: ifne            713
        //   440: aload_0         /* this */
        //   441: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.fluidHandler:Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;
        //   444: invokevirtual   net/ndrei/teslacorelib/inventory/SidedFluidHandler.getTanks:()[Lnet/minecraftforge/fluids/IFluidTank;
        //   447: astore          8
        //   449: nop            
        //   450: aload           $receiver$iv
        //   452: astore          9
        //   454: new             Ljava/util/ArrayList;
        //   457: dup            
        //   458: invokespecial   java/util/ArrayList.<init>:()V
        //   461: checkcast       Ljava/util/Collection;
        //   464: astore          destination$iv$iv
        //   466: aload           $receiver$iv$iv
        //   468: arraylength    
        //   469: istore          11
        //   471: iconst_0       
        //   472: istore          12
        //   474: iload           12
        //   476: iload           11
        //   478: if_icmpge       512
        //   481: aload           $receiver$iv$iv
        //   483: iload           12
        //   485: aaload         
        //   486: astore          element$iv$iv
        //   488: aload           element$iv$iv
        //   490: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   493: ifeq            506
        //   496: aload           destination$iv$iv
        //   498: aload           element$iv$iv
        //   500: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   505: pop            
        //   506: iinc            12, 1
        //   509: goto            474
        //   512: aload           destination$iv$iv
        //   514: checkcast       Ljava/util/List;
        //   517: checkcast       Ljava/lang/Iterable;
        //   520: astore          8
        //   522: nop            
        //   523: aload           $receiver$iv
        //   525: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   530: astore          9
        //   532: aload           9
        //   534: invokeinterface java/util/Iterator.hasNext:()Z
        //   539: ifeq            581
        //   542: aload           9
        //   544: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   549: astore          element$iv
        //   551: aload           element$iv
        //   553: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   556: astore          it
        //   558: aload           it
        //   560: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredFluidHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //   563: aload           color
        //   565: if_acmpne       572
        //   568: iconst_1       
        //   569: goto            573
        //   572: iconst_0       
        //   573: ifeq            532
        //   576: aload           element$iv
        //   578: goto            582
        //   581: aconst_null    
        //   582: astore          null
        //   584: aload           8
        //   586: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredFluidHandler;
        //   589: astore          it
        //   591: aload           it
        //   593: instanceof      Lnet/ndrei/teslacorelib/inventory/ITypedFluidTank;
        //   596: ifeq            618
        //   599: aload           it
        //   601: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredFluidHandler.getTankType:()Lnet/ndrei/teslacorelib/inventory/FluidTankType;
        //   604: getstatic       net/ndrei/teslacorelib/inventory/FluidTankType.INPUT:Lnet/ndrei/teslacorelib/inventory/FluidTankType;
        //   607: if_acmpne       618
        //   610: aload           it
        //   612: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredFluidHandler.getInnerTank:()Lnet/minecraftforge/fluids/IFluidTank;
        //   615: goto            623
        //   618: aload           it
        //   620: checkcast       Lnet/minecraftforge/fluids/IFluidTank;
        //   623: nop            
        //   624: nop            
        //   625: astore          tank
        //   627: aload           tank
        //   629: ifnull          713
        //   632: aload_2         /* player */
        //   633: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   636: dup            
        //   637: ldc_w           "player.inventory"
        //   640: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   643: aload           stack
        //   645: aload           tank
        //   647: invokestatic    net/ndrei/teslacorelib/utils/FluidextensionsKt.fillFrom:(Lnet/minecraft/item/ItemStack;Lnet/minecraftforge/fluids/IFluidTank;)Lnet/minecraft/item/ItemStack;
        //   650: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70437_b:(Lnet/minecraft/item/ItemStack;)V
        //   653: aload_2         /* player */
        //   654: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71135_a:Lnet/minecraft/network/NetHandlerPlayServer;
        //   657: new             Lnet/minecraft/network/play/server/SPacketSetSlot;
        //   660: dup            
        //   661: iconst_m1      
        //   662: iconst_0       
        //   663: aload_2         /* player */
        //   664: getfield        net/minecraft/entity/player/EntityPlayerMP.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //   667: dup            
        //   668: ldc_w           "player.inventory"
        //   671: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   674: invokevirtual   net/minecraft/entity/player/InventoryPlayer.func_70445_o:()Lnet/minecraft/item/ItemStack;
        //   677: invokespecial   net/minecraft/network/play/server/SPacketSetSlot.<init>:(IILnet/minecraft/item/ItemStack;)V
        //   680: checkcast       Lnet/minecraft/network/Packet;
        //   683: invokevirtual   net/minecraft/network/NetHandlerPlayServer.func_147359_a:(Lnet/minecraft/network/Packet;)V
        //   686: aload_0         /* this */
        //   687: ldc_w           "fluids"
        //   690: iconst_0       
        //   691: iconst_2       
        //   692: aconst_null    
        //   693: invokestatic    net/ndrei/teslacorelib/tileentities/SyncTileEntity.partialSync$default:(Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity;Ljava/lang/String;ZILjava/lang/Object;)V
        //   696: goto            713
        //   699: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //   702: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.getLogger:()Lorg/apache/logging/log4j/Logger;
        //   705: ldc_w           "Cannot fill a tank without a player!"
        //   708: invokeinterface org/apache/logging/log4j/Logger.error:(Ljava/lang/String;)V
        //   713: aconst_null    
        //   714: areturn        
        //   715: aload_0         /* this */
        //   716: aload_1         /* messageType */
        //   717: aload_2         /* player */
        //   718: aload_3         /* compound */
        //   719: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity.processClientMessage:(Ljava/lang/String;Lnet/minecraft/entity/player/EntityPlayerMP;Lnet/minecraft/nbt/NBTTagCompound;)Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;
        //   722: areturn        
        //    StackMapTable: 00 20 50 07 02 31 FC 00 1F 07 02 31 0D 0D 1B 41 07 01 B1 FF 00 42 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 03 04 07 03 04 07 01 AB 01 01 00 00 FC 00 1F 07 02 8D FA 00 05 FF 00 13 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 00 01 00 00 FF 00 27 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 07 02 9E 01 00 00 40 01 FF 00 07 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 00 01 00 00 40 07 01 C6 FF 00 4F 00 05 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 00 00 0D 01 1B 41 07 01 B1 FF 00 42 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 03 04 07 03 04 07 01 AB 01 01 00 00 FC 00 1F 07 02 8D FA 00 05 FF 00 13 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 00 01 00 00 FF 00 27 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 07 02 9E 01 00 00 40 01 FF 00 07 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 A0 07 01 B3 07 01 C6 00 01 00 00 40 07 01 C6 FF 00 23 00 0D 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 07 01 B1 07 02 3B 00 07 01 C6 07 02 9E 07 01 C6 00 01 00 00 44 07 02 8D FF 00 4B 00 05 07 00 02 07 02 31 07 03 BF 07 02 00 07 02 31 00 00 0D FA 00 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        if (Intrinsics.areEqual((Object)messageType, (Object)"TOGGLE_SIDE")) {
            final EnumDyeColor color = EnumDyeColor.func_176764_b(compound.func_74762_e("color"));
            final EnumFacing facing = EnumFacing.func_82600_a(compound.func_74762_e("side"));
            final SidedItemHandlerConfig sideConfig = this.sideConfig;
            final EnumDyeColor color2 = color;
            Intrinsics.checkExpressionValueIsNotNull((Object)color2, "color");
            final EnumFacing side = facing;
            Intrinsics.checkExpressionValueIsNotNull((Object)side, "facing");
            sideConfig.toggleSide(color2, side);
        }
        else if (Intrinsics.areEqual((Object)messageType, (Object)"TOGGLE_LOCK")) {
            final EnumDyeColor func_176764_b;
            final EnumDyeColor color = func_176764_b = EnumDyeColor.func_176764_b(compound.func_74762_e("color"));
            Intrinsics.checkExpressionValueIsNotNull((Object)func_176764_b, "color");
            this.toggleInventoryLock(func_176764_b);
        }
        else if (Intrinsics.areEqual((Object)messageType, (Object)"PAUSE_MACHINE")) {
            final boolean pause = compound.func_74767_n("pause");
            if (pause != this.isPaused()) {
                this.togglePause();
            }
        }
        else if (Intrinsics.areEqual((Object)messageType, (Object)"REDSTONE_CONTROL")) {
            final String func_74779_i = compound.func_74779_i("setting");
            Intrinsics.checkExpressionValueIsNotNull((Object)func_74779_i, "compound.getString(\"setting\")");
            this.redstoneSetting = RedstoneControl.valueOf(func_74779_i);
        }
        return super.processClientMessage(messageType, compound);
    }
    
    @NotNull
    protected final EnumFacing orientFacing(@Nullable final EnumFacing facing) {
        if (facing == null) {
            return EnumFacing.NORTH;
        }
        if (facing == EnumFacing.UP || facing == EnumFacing.DOWN) {
            return facing;
        }
        final EnumFacing machineFacing = this.getFacing();
        if (machineFacing == EnumFacing.EAST) {
            final EnumFacing func_176746_e = facing.func_176746_e();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_176746_e, "facing.rotateY()");
            return func_176746_e;
        }
        if (machineFacing == EnumFacing.NORTH) {
            final EnumFacing func_176734_d = facing.func_176734_d();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_176734_d, "facing.opposite");
            return func_176734_d;
        }
        if (machineFacing == EnumFacing.WEST) {
            final EnumFacing func_176735_f = facing.func_176735_f();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_176735_f, "facing.rotateYCCW()");
            return func_176735_f;
        }
        return facing;
    }
    
    public boolean hasCapability(@NotNull final Capability<?> capability, @Nullable final EnumFacing facing) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "capability"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: aload_2         /* facing */
        //     9: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.orientFacing:(Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/util/EnumFacing;
        //    12: astore_3        /* oriented */
        //    13: aload_1         /* capability */
        //    14: getstatic       net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.INSTANCE:Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities;
        //    17: invokevirtual   net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.getCAPABILITY_GUI_CONTAINER:()Lnet/minecraftforge/common/capabilities/Capability;
        //    20: if_acmpne       25
        //    23: iconst_1       
        //    24: ireturn        
        //    25: aload_1         /* capability */
        //    26: getstatic       net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.INSTANCE:Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities;
        //    29: invokevirtual   net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.getCAPABILITY_WRENCH:()Lnet/minecraftforge/common/capabilities/Capability;
        //    32: if_acmpne       37
        //    35: iconst_1       
        //    36: ireturn        
        //    37: aload_0         /* this */
        //    38: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.isPaused:()Z
        //    41: ifne            300
        //    44: aload_0         /* this */
        //    45: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.supportsAddons:()Z
        //    48: ifeq            241
        //    51: aload_0         /* this */
        //    52: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //    55: ifne            241
        //    58: nop            
        //    59: aload_0         /* this */
        //    60: iconst_1       
        //    61: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //    64: aload_0         /* this */
        //    65: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getAddons:()Ljava/util/List;
        //    68: checkcast       Ljava/lang/Iterable;
        //    71: astore          $receiver$iv
        //    73: aload           $receiver$iv
        //    75: astore          5
        //    77: new             Ljava/util/ArrayList;
        //    80: dup            
        //    81: invokespecial   java/util/ArrayList.<init>:()V
        //    84: checkcast       Ljava/util/Collection;
        //    87: astore          destination$iv$iv
        //    89: aload           $receiver$iv$iv
        //    91: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    96: astore          7
        //    98: aload           7
        //   100: invokeinterface java/util/Iterator.hasNext:()Z
        //   105: ifeq            138
        //   108: aload           7
        //   110: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   115: astore          element$iv$iv
        //   117: aload           element$iv$iv
        //   119: instanceof      Lnet/ndrei/teslacorelib/capabilities/ICapabilityAddon;
        //   122: ifeq            98
        //   125: aload           destination$iv$iv
        //   127: aload           element$iv$iv
        //   129: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   134: pop            
        //   135: goto            98
        //   138: aload           destination$iv$iv
        //   140: checkcast       Ljava/util/List;
        //   143: checkcast       Ljava/lang/Iterable;
        //   146: astore          4
        //   148: nop            
        //   149: aload           $receiver$iv
        //   151: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   156: astore          5
        //   158: aload           5
        //   160: invokeinterface java/util/Iterator.hasNext:()Z
        //   165: ifeq            222
        //   168: aload           5
        //   170: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   175: astore          element$iv
        //   177: aload           element$iv
        //   179: checkcast       Lnet/ndrei/teslacorelib/capabilities/ICapabilityAddon;
        //   182: astore          it
        //   184: aload           it
        //   186: aload_0         /* this */
        //   187: aload_1         /* capability */
        //   188: aload_2         /* facing */
        //   189: aload_3         /* oriented */
        //   190: invokeinterface net/ndrei/teslacorelib/capabilities/ICapabilityAddon.hasCapability:(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Boolean;
        //   195: astore          hasCap
        //   197: aload           hasCap
        //   199: ifnull          217
        //   202: aload           hasCap
        //   204: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   207: istore          17
        //   209: aload_0         /* this */
        //   210: iconst_0       
        //   211: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   214: iload           17
        //   216: ireturn        
        //   217: nop            
        //   218: nop            
        //   219: goto            158
        //   222: nop            
        //   223: aload_0         /* this */
        //   224: iconst_0       
        //   225: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   228: goto            241
        //   231: astore          4
        //   233: aload_0         /* this */
        //   234: iconst_0       
        //   235: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   238: aload           4
        //   240: athrow         
        //   241: aload_1         /* capability */
        //   242: getstatic       net/minecraftforge/items/CapabilityItemHandler.ITEM_HANDLER_CAPABILITY:Lnet/minecraftforge/common/capabilities/Capability;
        //   245: if_acmpne       286
        //   248: aload_0         /* this */
        //   249: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //   252: aload_3         /* oriented */
        //   253: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getSlotsForFace:(Lnet/minecraft/util/EnumFacing;)[I
        //   256: astore          slots
        //   258: aload           slots
        //   260: astore          5
        //   262: aload           5
        //   264: astore          6
        //   266: aload           6
        //   268: arraylength    
        //   269: ifne            276
        //   272: iconst_1       
        //   273: goto            277
        //   276: iconst_0       
        //   277: ifne            284
        //   280: iconst_1       
        //   281: goto            285
        //   284: iconst_0       
        //   285: ireturn        
        //   286: aload_0         /* this */
        //   287: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.fluidHandler:Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;
        //   290: aload_1         /* capability */
        //   291: aload_3         /* oriented */
        //   292: invokevirtual   net/ndrei/teslacorelib/inventory/SidedFluidHandler.hasCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Z
        //   295: ifeq            300
        //   298: iconst_1       
        //   299: ireturn        
        //   300: aload_0         /* this */
        //   301: aload_1         /* capability */
        //   302: aload_2         /* facing */
        //   303: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity.hasCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Z
        //   306: ireturn        
        //    Signature:
        //  (Lnet/minecraftforge/common/capabilities/Capability<*>;Lnet/minecraft/util/EnumFacing;)Z
        //    StackMapTable: 00 0F FC 00 19 07 03 A1 0B FF 00 3C 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 27 FF 00 13 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 3A 00 09 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 04 6C 07 01 D3 00 00 FF 00 04 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 08 00 04 07 00 02 07 04 6A 07 03 A1 07 03 A1 00 01 07 04 74 09 FE 00 22 07 04 7F 07 04 7F 07 04 7F 40 01 06 40 01 F8 00 00 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  58     209    231    241    Any
        //  217    223    231    241    Any
        //  231    233    231    241    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public <T> T getCapability(@NotNull final Capability<T> capability, @Nullable final EnumFacing facing) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "capability"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: aload_2         /* facing */
        //     9: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.orientFacing:(Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/util/EnumFacing;
        //    12: astore_3        /* oriented */
        //    13: aload_0         /* this */
        //    14: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.supportsAddons:()Z
        //    17: ifeq            207
        //    20: aload_0         /* this */
        //    21: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //    24: ifne            207
        //    27: nop            
        //    28: aload_0         /* this */
        //    29: iconst_1       
        //    30: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //    33: aload_0         /* this */
        //    34: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getAddons:()Ljava/util/List;
        //    37: checkcast       Ljava/lang/Iterable;
        //    40: astore          $receiver$iv
        //    42: aload           $receiver$iv
        //    44: astore          5
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: invokespecial   java/util/ArrayList.<init>:()V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv$iv
        //    58: aload           $receiver$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          7
        //    67: aload           7
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            107
        //    77: aload           7
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          element$iv$iv
        //    86: aload           element$iv$iv
        //    88: instanceof      Lnet/ndrei/teslacorelib/capabilities/ICapabilityAddon;
        //    91: ifeq            67
        //    94: aload           destination$iv$iv
        //    96: aload           element$iv$iv
        //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   103: pop            
        //   104: goto            67
        //   107: aload           destination$iv$iv
        //   109: checkcast       Ljava/util/List;
        //   112: checkcast       Ljava/lang/Iterable;
        //   115: astore          4
        //   117: nop            
        //   118: aload           $receiver$iv
        //   120: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   125: astore          5
        //   127: aload           5
        //   129: invokeinterface java/util/Iterator.hasNext:()Z
        //   134: ifeq            188
        //   137: aload           5
        //   139: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   144: astore          element$iv
        //   146: aload           element$iv
        //   148: checkcast       Lnet/ndrei/teslacorelib/capabilities/ICapabilityAddon;
        //   151: astore          it
        //   153: aload           it
        //   155: aload_0         /* this */
        //   156: aload_1         /* capability */
        //   157: aload_2         /* facing */
        //   158: aload_3         /* oriented */
        //   159: invokeinterface net/ndrei/teslacorelib/capabilities/ICapabilityAddon.getCapability:(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;
        //   164: astore          cap
        //   166: aload           cap
        //   168: ifnull          183
        //   171: aload           cap
        //   173: astore          17
        //   175: aload_0         /* this */
        //   176: iconst_0       
        //   177: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   180: aload           17
        //   182: areturn        
        //   183: nop            
        //   184: nop            
        //   185: goto            127
        //   188: nop            
        //   189: aload_0         /* this */
        //   190: iconst_0       
        //   191: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   194: goto            207
        //   197: astore          4
        //   199: aload_0         /* this */
        //   200: iconst_0       
        //   201: putfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.isProcessingCapAddons:Z
        //   204: aload           4
        //   206: athrow         
        //   207: aload_1         /* capability */
        //   208: getstatic       net/minecraftforge/items/CapabilityItemHandler.ITEM_HANDLER_CAPABILITY:Lnet/minecraftforge/common/capabilities/Capability;
        //   211: if_acmpne       228
        //   214: aload_0         /* this */
        //   215: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //   218: aload_3         /* oriented */
        //   219: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getSideWrapper:(Lnet/minecraft/util/EnumFacing;)Lnet/ndrei/teslacorelib/inventory/SidedItemHandlerWrapper;
        //   222: checkcast       Ljava/lang/Object;
        //   225: goto            285
        //   228: aload_1         /* capability */
        //   229: getstatic       net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.INSTANCE:Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities;
        //   232: invokevirtual   net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.getCAPABILITY_GUI_CONTAINER:()Lnet/minecraftforge/common/capabilities/Capability;
        //   235: if_acmpne       245
        //   238: aload_0         /* this */
        //   239: checkcast       Ljava/lang/Object;
        //   242: goto            285
        //   245: aload_1         /* capability */
        //   246: getstatic       net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.INSTANCE:Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities;
        //   249: invokevirtual   net/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities.getCAPABILITY_WRENCH:()Lnet/minecraftforge/common/capabilities/Capability;
        //   252: if_acmpne       262
        //   255: aload_0         /* this */
        //   256: checkcast       Ljava/lang/Object;
        //   259: goto            285
        //   262: aload_0         /* this */
        //   263: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.fluidHandler:Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;
        //   266: aload_1         /* capability */
        //   267: aload_3         /* oriented */
        //   268: invokevirtual   net/ndrei/teslacorelib/inventory/SidedFluidHandler.getCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;
        //   271: dup            
        //   272: ifnull          278
        //   275: goto            285
        //   278: pop            
        //   279: aload_0         /* this */
        //   280: aload_1         /* capability */
        //   281: aload_2         /* facing */
        //   282: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity.getCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;
        //   285: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lnet/minecraftforge/common/capabilities/Capability<TT;>;Lnet/minecraft/util/EnumFacing;)TT;
        //    StackMapTable: 00 0C FF 00 43 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 27 FF 00 13 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 37 00 09 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 04 6C 07 01 C6 00 00 FF 00 04 00 08 07 00 02 07 04 6A 07 03 A1 07 03 A1 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FF 00 08 00 04 07 00 02 07 04 6A 07 03 A1 07 03 A1 00 01 07 04 74 09 14 10 10 4F 07 01 C6 46 07 01 C6
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     175    197    207    Any
        //  183    189    197    207    Any
        //  197    199    197    207    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<HudInfoLine> getHudLines(@Nullable final EnumFacing face) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: iconst_2       
        //     5: invokespecial   kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //     8: dup            
        //     9: aload_1         /* face */
        //    10: ifnull          198
        //    13: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //    16: getfield        net/minecraft/client/Minecraft.field_71439_g:Lnet/minecraft/client/entity/EntityPlayerSP;
        //    19: dup            
        //    20: ldc_w           "Minecraft.getMinecraft().player"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: invokevirtual   net/minecraft/client/entity/EntityPlayerSP.func_70093_af:()Z
        //    29: ifeq            198
        //    32: iconst_1       
        //    33: anewarray       Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //    36: dup            
        //    37: iconst_0       
        //    38: new             Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //    41: dup            
        //    42: getstatic       java/awt/Color.LIGHT_GRAY:Ljava/awt/Color;
        //    45: dup            
        //    46: ldc_w           "Color.LIGHT_GRAY"
        //    49: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    52: getstatic       java/awt/Color.LIGHT_GRAY:Ljava/awt/Color;
        //    55: dup            
        //    56: ldc_w           "Color.LIGHT_GRAY"
        //    59: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    62: ldc_w           0.24
        //    65: invokestatic    net/ndrei/teslacorelib/utils/MiscextensionsKt.withAlpha:(Ljava/awt/Color;F)Ljava/awt/Color;
        //    68: new             Ljava/lang/StringBuilder;
        //    71: dup            
        //    72: invokespecial   java/lang/StringBuilder.<init>:()V
        //    75: ldc_w           "Side: "
        //    78: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    81: aload_0         /* this */
        //    82: aload_1         /* face */
        //    83: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getSideDirection:(Lnet/minecraft/util/EnumFacing;)Ljava/lang/String;
        //    86: astore_2       
        //    87: astore          14
        //    89: astore          13
        //    91: astore          12
        //    93: astore          11
        //    95: astore          10
        //    97: istore          9
        //    99: astore          8
        //   101: astore          7
        //   103: astore          6
        //   105: astore          5
        //   107: aload_2        
        //   108: dup            
        //   109: ifnonnull       123
        //   112: new             Lkotlin/TypeCastException;
        //   115: dup            
        //   116: ldc_w           "null cannot be cast to non-null type java.lang.String"
        //   119: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   122: athrow         
        //   123: invokevirtual   java/lang/String.toUpperCase:()Ljava/lang/String;
        //   126: dup            
        //   127: ldc_w           "(this as java.lang.String).toUpperCase()"
        //   130: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   133: astore          15
        //   135: aload           5
        //   137: aload           6
        //   139: aload           7
        //   141: aload           8
        //   143: iload           9
        //   145: aload           10
        //   147: aload           11
        //   149: aload           12
        //   151: aload           13
        //   153: aload           14
        //   155: aload           15
        //   157: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   160: ldc_w           " ("
        //   163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   166: aload_1         /* face */
        //   167: invokevirtual   net/minecraft/util/EnumFacing.toString:()Ljava/lang/String;
        //   170: dup            
        //   171: ldc_w           "face.toString()"
        //   174: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   177: invokestatic    kotlin/text/StringsKt.capitalize:(Ljava/lang/String;)Ljava/lang/String;
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   183: bipush          41
        //   185: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   191: invokespecial   net/ndrei/teslacorelib/render/HudInfoLine.<init>:(Ljava/awt/Color;Ljava/awt/Color;Ljava/lang/String;)V
        //   194: aastore        
        //   195: goto            202
        //   198: iconst_0       
        //   199: anewarray       Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //   202: invokevirtual   kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //   205: dup            
        //   206: aload_0         /* this */
        //   207: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getHudLines:()Ljava/util/List;
        //   210: checkcast       Ljava/util/Collection;
        //   213: astore_2       
        //   214: astore          6
        //   216: astore          5
        //   218: aload_2         /* $receiver$iv */
        //   219: dup            
        //   220: ifnonnull       234
        //   223: new             Lkotlin/TypeCastException;
        //   226: dup            
        //   227: ldc_w           "null cannot be cast to non-null type java.util.Collection<T>"
        //   230: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   233: athrow         
        //   234: astore_3        /* thisCollection$iv */
        //   235: aload_3         /* thisCollection$iv */
        //   236: iconst_0       
        //   237: anewarray       Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //   240: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   245: dup            
        //   246: ifnonnull       260
        //   249: new             Lkotlin/TypeCastException;
        //   252: dup            
        //   253: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   256: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   259: athrow         
        //   260: astore          7
        //   262: aload           5
        //   264: aload           6
        //   266: aload           7
        //   268: invokevirtual   kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //   271: dup            
        //   272: invokevirtual   kotlin/jvm/internal/SpreadBuilder.size:()I
        //   275: anewarray       Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //   278: invokevirtual   kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   281: checkcast       [Lnet/ndrei/teslacorelib/render/HudInfoLine;
        //   284: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   287: areturn        
        //    Signature:
        //  (Lnet/minecraft/util/EnumFacing;)Ljava/util/List<Lnet/ndrei/teslacorelib/render/HudInfoLine;>;
        //    StackMapTable: 00 05 FF 00 7B 00 0F 07 00 02 07 03 A1 07 02 31 00 00 07 04 96 07 04 96 07 04 C9 07 04 C9 01 08 00 26 08 00 26 07 04 AC 07 04 AC 07 04 BB 00 01 07 02 31 FF 00 4A 00 02 07 00 02 07 03 A1 00 02 07 04 96 07 04 96 FF 00 03 00 02 07 00 02 07 03 A1 00 03 07 04 96 07 04 96 07 04 C9 FF 00 1F 00 07 07 00 02 07 03 A1 07 01 AB 00 00 07 04 96 07 04 96 00 01 07 01 AB FF 00 19 00 07 07 00 02 07 03 A1 07 01 AB 07 01 AB 00 07 04 96 07 04 96 00 01 07 04 F0
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected final String getSideDirection(@NotNull final EnumFacing face) {
        Intrinsics.checkParameterIsNotNull((Object)face, "face");
        final EnumFacing facing = this.getFacing();
        return (facing == face) ? "front" : ((facing == face.func_176734_d()) ? "back" : ((facing == face.func_176746_e()) ? "right" : ((facing == face.func_176735_f()) ? "left" : "[error]")));
    }
    
    @NotNull
    protected List<HudInfoLine> getHudLines() {
        List mutableList;
        if (this.isPaused()) {
            final HudInfoLine[] array = { null };
            final int n = 0;
            final Color red = Color.RED;
            Intrinsics.checkExpressionValueIsNotNull((Object)red, "Color.RED");
            final Color red2 = Color.RED;
            Intrinsics.checkExpressionValueIsNotNull((Object)red2, "Color.RED");
            array[n] = new HudInfoLine(red, MiscextensionsKt.withAlpha(red2, 0.24f), "paused").setTextAlignment(HudInfoLine.TextAlignment.CENTER);
            mutableList = CollectionsKt.mutableListOf((Object[])array);
        }
        else {
            mutableList = new ArrayList<HudInfoLine>();
        }
        return mutableList;
    }
    
    @NotNull
    @Override
    public EnumActionResult onWrenchUse(@NotNull final TeslaWrench wrench, @NotNull final EntityPlayer player, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final EnumHand hand, @NotNull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        Intrinsics.checkParameterIsNotNull((Object)wrench, "wrench");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)hand, "hand");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        if (!this.func_145831_w().field_72995_K) {
            if (player.func_70093_af()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74782_a("tileentity", (NBTBase)this.writeToNBT());
                final ItemStack stack = new ItemStack(Item.func_150898_a(this.func_145838_q()), 1);
                stack.func_77982_d(nbt);
                final BlockPos spawnPos = this.func_174877_v();
                this.wasPickedUpInItemStack = true;
                this.func_145831_w().func_175698_g(spawnPos);
                final ItemStack stack2 = stack;
                final BlockPos spawnPos2 = spawnPos;
                Intrinsics.checkExpressionValueIsNotNull((Object)spawnPos2, "spawnPos");
                this.spawnItem(stack2, spawnPos2, true);
            }
            else if (this.func_145838_q() instanceof OrientedBlock) {
                try {
                    return this.func_145838_q().rotateBlock(this.func_145831_w(), this.func_174877_v(), EnumFacing.UP) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
                }
                finally {
                    this.func_145831_w().func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    @NotNull
    public List<TileEntitySpecialRenderer<TileEntity>> getRenderers() {
        return CollectionsKt.mutableListOf((Object[])new TileEntitySpecialRenderer[] { HudInfoRenderer.INSTANCE });
    }
    
    @NotNull
    @Override
    public BasicTeslaContainer<?> getContainer(final int id, @NotNull final EntityPlayer player) {
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        return new BasicTeslaContainer<Object>(this, player);
    }
    
    @NotNull
    @Override
    public BasicTeslaGuiContainer<?> getGuiContainer(final int id, @NotNull final EntityPlayer player) {
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        return new BasicTeslaGuiContainer<Object>(id, this.getContainer(id, player), this);
    }
    
    @NotNull
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "container"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    com/google/common/collect/Lists.newArrayList:()Ljava/util/ArrayList;
        //    10: astore_2        /* pieces */
        //    11: aload_0         /* this */
        //    12: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.canBePaused:()Z
        //    15: ifeq            39
        //    18: aload_0         /* this */
        //    19: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getShowPauseDrawerPiece:()Z
        //    22: ifeq            39
        //    25: aload_2         /* pieces */
        //    26: new             Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity$getGuiContainerPieces$1;
        //    29: dup            
        //    30: aload_0         /* this */
        //    31: iconst_0       
        //    32: invokespecial   net/ndrei/teslacorelib/tileentities/SidedTileEntity$getGuiContainerPieces$1.<init>:(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;I)V
        //    35: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    38: pop            
        //    39: aload_2         /* pieces */
        //    40: new             Lnet/ndrei/teslacorelib/gui/MachineNameGuiPiece;
        //    43: dup            
        //    44: new             Ljava/lang/StringBuilder;
        //    47: dup            
        //    48: invokespecial   java/lang/StringBuilder.<init>:()V
        //    51: aload_0         /* this */
        //    52: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.func_145838_q:()Lnet/minecraft/block/Block;
        //    55: dup            
        //    56: ldc_w           "this.getBlockType()"
        //    59: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    62: invokevirtual   net/minecraft/block/Block.func_149739_a:()Ljava/lang/String;
        //    65: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    68: ldc_w           ".name"
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    74: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    77: bipush          7
        //    79: bipush          7
        //    81: sipush          162
        //    84: bipush          12
        //    86: invokespecial   net/ndrei/teslacorelib/gui/MachineNameGuiPiece.<init>:(Ljava/lang/String;IIII)V
        //    89: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    92: pop            
        //    93: aload_2         /* pieces */
        //    94: new             Lnet/ndrei/teslacorelib/gui/PlayerInventoryBackground;
        //    97: dup            
        //    98: bipush          7
        //   100: bipush          101
        //   102: sipush          162
        //   105: bipush          54
        //   107: invokespecial   net/ndrei/teslacorelib/gui/PlayerInventoryBackground.<init>:(IIII)V
        //   110: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: aload_0         /* this */
        //   115: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getShowSideConfiguratorPiece:()Z
        //   118: ifeq            175
        //   121: new             Lnet/ndrei/teslacorelib/gui/SideConfigurator;
        //   124: dup            
        //   125: bipush          7
        //   127: bipush          101
        //   129: sipush          162
        //   132: bipush          54
        //   134: aload_0         /* this */
        //   135: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.sideConfig:Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;
        //   138: aload_0         /* this */
        //   139: invokespecial   net/ndrei/teslacorelib/gui/SideConfigurator.<init>:(IIIILnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;)V
        //   142: astore_3        /* configurator */
        //   143: aload_2         /* pieces */
        //   144: aload_3         /* configurator */
        //   145: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   148: pop            
        //   149: aload_2         /* pieces */
        //   150: new             Lnet/ndrei/teslacorelib/gui/SideConfigSelector;
        //   153: dup            
        //   154: bipush          7
        //   156: bipush          81
        //   158: sipush          162
        //   161: bipush          18
        //   163: aload_0         /* this */
        //   164: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.sideConfig:Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;
        //   167: aload_3         /* configurator */
        //   168: invokespecial   net/ndrei/teslacorelib/gui/SideConfigSelector.<init>:(IIIILnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;Lnet/ndrei/teslacorelib/gui/SideConfigurator;)V
        //   171: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   174: pop            
        //   175: iconst_0       
        //   176: aload_0         /* this */
        //   177: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //   180: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //   183: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //   186: checkcast       Ljava/lang/Iterable;
        //   189: astore_3       
        //   190: nop            
        //   191: aload_3         /* $receiver$iv */
        //   192: astore          4
        //   194: new             Ljava/util/ArrayList;
        //   197: dup            
        //   198: aload_3         /* $receiver$iv */
        //   199: bipush          10
        //   201: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   204: invokespecial   java/util/ArrayList.<init>:(I)V
        //   207: checkcast       Ljava/util/Collection;
        //   210: astore          destination$iv$iv
        //   212: aload           $receiver$iv$iv
        //   214: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   219: astore          6
        //   221: aload           6
        //   223: invokeinterface java/util/Iterator.hasNext:()Z
        //   228: ifeq            273
        //   231: aload           6
        //   233: checkcast       Lkotlin/collections/IntIterator;
        //   236: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   239: istore          item$iv$iv
        //   241: aload           destination$iv$iv
        //   243: iload           item$iv$iv
        //   245: istore          8
        //   247: astore          12
        //   249: aload_0         /* this */
        //   250: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //   253: iload           it
        //   255: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //   258: astore          13
        //   260: aload           12
        //   262: aload           13
        //   264: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   269: pop            
        //   270: goto            221
        //   273: aload           destination$iv$iv
        //   275: checkcast       Ljava/util/List;
        //   278: checkcast       Ljava/lang/Iterable;
        //   281: astore_3       
        //   282: nop            
        //   283: aload_3         /* $receiver$iv */
        //   284: astore          4
        //   286: new             Ljava/util/ArrayList;
        //   289: dup            
        //   290: invokespecial   java/util/ArrayList.<init>:()V
        //   293: checkcast       Ljava/util/Collection;
        //   296: astore          destination$iv$iv
        //   298: aload           $receiver$iv$iv
        //   300: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   305: astore          6
        //   307: aload           6
        //   309: invokeinterface java/util/Iterator.hasNext:()Z
        //   314: ifeq            347
        //   317: aload           6
        //   319: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   324: astore          element$iv$iv
        //   326: aload           element$iv$iv
        //   328: instanceof      Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;
        //   331: ifeq            307
        //   334: aload           destination$iv$iv
        //   336: aload           element$iv$iv
        //   338: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   343: pop            
        //   344: goto            307
        //   347: aload           destination$iv$iv
        //   349: checkcast       Ljava/util/List;
        //   352: checkcast       Ljava/lang/Iterable;
        //   355: astore_3       
        //   356: nop            
        //   357: aload_3         /* $receiver$iv */
        //   358: astore          4
        //   360: new             Ljava/util/ArrayList;
        //   363: dup            
        //   364: aload_3         /* $receiver$iv */
        //   365: bipush          10
        //   367: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   370: invokespecial   java/util/ArrayList.<init>:(I)V
        //   373: checkcast       Ljava/util/Collection;
        //   376: astore          destination$iv$iv
        //   378: aload           $receiver$iv$iv
        //   380: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   385: astore          6
        //   387: aload           6
        //   389: invokeinterface java/util/Iterator.hasNext:()Z
        //   394: ifeq            440
        //   397: aload           6
        //   399: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   404: astore          item$iv$iv
        //   406: aload           destination$iv$iv
        //   408: aload           item$iv$iv
        //   410: checkcast       Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;
        //   413: astore          8
        //   415: astore          12
        //   417: aload           it
        //   419: aload_1         /* container */
        //   420: invokeinterface net/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider.getGuiContainerPieces:(Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;)Ljava/util/List;
        //   425: astore          13
        //   427: aload           12
        //   429: aload           13
        //   431: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   436: pop            
        //   437: goto            387
        //   440: aload           destination$iv$iv
        //   442: checkcast       Ljava/util/List;
        //   445: checkcast       Ljava/lang/Iterable;
        //   448: astore_3       
        //   449: nop            
        //   450: aload_3         /* $receiver$iv */
        //   451: astore          4
        //   453: new             Ljava/util/ArrayList;
        //   456: dup            
        //   457: invokespecial   java/util/ArrayList.<init>:()V
        //   460: checkcast       Ljava/util/Collection;
        //   463: astore          destination$iv$iv
        //   465: aload           $receiver$iv$iv
        //   467: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   472: astore          6
        //   474: aload           6
        //   476: invokeinterface java/util/Iterator.hasNext:()Z
        //   481: ifeq            531
        //   484: aload           6
        //   486: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   491: astore          element$iv$iv
        //   493: aload           element$iv$iv
        //   495: checkcast       Ljava/util/List;
        //   498: astore          it
        //   500: aload           it
        //   502: invokeinterface java/util/List.size:()I
        //   507: ifle            514
        //   510: iconst_1       
        //   511: goto            515
        //   514: iconst_0       
        //   515: ifeq            474
        //   518: aload           destination$iv$iv
        //   520: aload           element$iv$iv
        //   522: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   527: pop            
        //   528: goto            474
        //   531: aload           destination$iv$iv
        //   533: checkcast       Ljava/util/List;
        //   536: checkcast       Ljava/lang/Iterable;
        //   539: astore_3       
        //   540: nop            
        //   541: aload_3         /* $receiver$iv */
        //   542: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   547: astore          4
        //   549: aload           4
        //   551: invokeinterface java/util/Iterator.hasNext:()Z
        //   556: ifeq            589
        //   559: aload           4
        //   561: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   566: astore          element$iv
        //   568: aload           element$iv
        //   570: checkcast       Ljava/util/List;
        //   573: astore          it
        //   575: aload_2         /* pieces */
        //   576: aload           it
        //   578: checkcast       Ljava/util/Collection;
        //   581: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   584: pop            
        //   585: nop            
        //   586: goto            549
        //   589: nop            
        //   590: aload_0         /* this */
        //   591: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.fluidHandler:Lnet/ndrei/teslacorelib/inventory/SidedFluidHandler;
        //   594: aload_1         /* container */
        //   595: invokevirtual   net/ndrei/teslacorelib/inventory/SidedFluidHandler.getGuiContainerPieces:(Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;)Ljava/util/List;
        //   598: astore_3        /* fluidPieces */
        //   599: aload_3         /* fluidPieces */
        //   600: invokeinterface java/util/List.size:()I
        //   605: ifle            617
        //   608: aload_2         /* pieces */
        //   609: aload_3         /* fluidPieces */
        //   610: checkcast       Ljava/util/Collection;
        //   613: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   616: pop            
        //   617: aload_0         /* this */
        //   618: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getAllowRedstoneControl:()Z
        //   621: ifeq            652
        //   624: aload_0         /* this */
        //   625: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.getShowRedstoneControlPiece:()Z
        //   628: ifeq            652
        //   631: aload_2         /* pieces */
        //   632: new             Lnet/ndrei/teslacorelib/gui/RedstoneTogglePiece;
        //   635: dup            
        //   636: aload_0         /* this */
        //   637: checkcast       Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;
        //   640: iconst_0       
        //   641: iconst_0       
        //   642: bipush          6
        //   644: aconst_null    
        //   645: invokespecial   net/ndrei/teslacorelib/gui/RedstoneTogglePiece.<init>:(Lnet/ndrei/teslacorelib/inventory/IRedstoneControlledMachine;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   648: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   651: pop            
        //   652: aload_2         /* pieces */
        //   653: dup            
        //   654: ldc_w           "pieces"
        //   657: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   660: checkcast       Ljava/util/List;
        //   663: areturn        
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;)Ljava/util/List<Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;>;
        //    StackMapTable: 00 10 FC 00 27 07 01 A2 FB 00 87 FF 00 2D 00 07 07 00 02 07 03 2E 07 01 A2 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 33 21 27 27 34 21 FD 00 27 07 01 C6 07 01 C4 40 01 F9 00 0F FF 00 11 00 07 07 00 02 07 03 2E 07 01 A2 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 27 FF 00 1B 00 07 07 00 02 07 03 2E 07 01 A2 07 01 C4 07 01 B3 07 01 C6 07 01 C6 00 00 22
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return this.showPauseDrawerPiece;
    }
    
    protected boolean getShowSideConfiguratorPiece() {
        return this.showSideConfiguratorPiece;
    }
    
    protected boolean getShowRedstoneControlPiece() {
        return this.showRedstoneControlPiece;
    }
    
    @NotNull
    public List<Slot> getSlots(@NotNull final BasicTeslaContainer<?> container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "container"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iconst_0       
        //     8: aload_0         /* this */
        //     9: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    12: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //    15: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2       
        //    22: nop            
        //    23: aload_2         /* $receiver$iv */
        //    24: astore_3       
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload_2         /* $receiver$iv */
        //    30: bipush          10
        //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: aload_3         /* $receiver$iv$iv */
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          5
        //    51: aload           5
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            103
        //    61: aload           5
        //    63: checkcast       Lkotlin/collections/IntIterator;
        //    66: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    69: istore          item$iv$iv
        //    71: aload           destination$iv$iv
        //    73: iload           item$iv$iv
        //    75: istore          7
        //    77: astore          14
        //    79: aload_0         /* this */
        //    80: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    83: iload           it
        //    85: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //    88: astore          15
        //    90: aload           14
        //    92: aload           15
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            51
        //   103: aload           destination$iv$iv
        //   105: checkcast       Ljava/util/List;
        //   108: checkcast       Ljava/lang/Iterable;
        //   111: astore_2       
        //   112: nop            
        //   113: aload_2         /* $receiver$iv */
        //   114: astore_3       
        //   115: new             Ljava/util/ArrayList;
        //   118: dup            
        //   119: invokespecial   java/util/ArrayList.<init>:()V
        //   122: checkcast       Ljava/util/Collection;
        //   125: astore          destination$iv$iv
        //   127: aload_3         /* $receiver$iv$iv */
        //   128: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   133: astore          5
        //   135: aload           5
        //   137: invokeinterface java/util/Iterator.hasNext:()Z
        //   142: ifeq            175
        //   145: aload           5
        //   147: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   152: astore          element$iv$iv
        //   154: aload           element$iv$iv
        //   156: instanceof      Lnet/ndrei/teslacorelib/containers/IContainerSlotsProvider;
        //   159: ifeq            135
        //   162: aload           destination$iv$iv
        //   164: aload           element$iv$iv
        //   166: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   171: pop            
        //   172: goto            135
        //   175: aload           destination$iv$iv
        //   177: checkcast       Ljava/util/List;
        //   180: checkcast       Ljava/lang/Iterable;
        //   183: astore_2       
        //   184: nop            
        //   185: aload_2         /* $receiver$iv */
        //   186: astore_3       
        //   187: new             Ljava/util/ArrayList;
        //   190: dup            
        //   191: aload_2         /* $receiver$iv */
        //   192: bipush          10
        //   194: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   197: invokespecial   java/util/ArrayList.<init>:(I)V
        //   200: checkcast       Ljava/util/Collection;
        //   203: astore          destination$iv$iv
        //   205: aload_3         /* $receiver$iv$iv */
        //   206: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   211: astore          5
        //   213: aload           5
        //   215: invokeinterface java/util/Iterator.hasNext:()Z
        //   220: ifeq            266
        //   223: aload           5
        //   225: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   230: astore          item$iv$iv
        //   232: aload           destination$iv$iv
        //   234: aload           item$iv$iv
        //   236: checkcast       Lnet/ndrei/teslacorelib/containers/IContainerSlotsProvider;
        //   239: astore          7
        //   241: astore          14
        //   243: aload           it
        //   245: aload_1         /* container */
        //   246: invokeinterface net/ndrei/teslacorelib/containers/IContainerSlotsProvider.getSlots:(Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;)Ljava/util/List;
        //   251: astore          15
        //   253: aload           14
        //   255: aload           15
        //   257: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   262: pop            
        //   263: goto            213
        //   266: aload           destination$iv$iv
        //   268: checkcast       Ljava/util/List;
        //   271: checkcast       Ljava/lang/Iterable;
        //   274: astore_2       
        //   275: nop            
        //   276: aload_2         /* $receiver$iv */
        //   277: astore_3       
        //   278: new             Ljava/util/ArrayList;
        //   281: dup            
        //   282: invokespecial   java/util/ArrayList.<init>:()V
        //   285: checkcast       Ljava/util/Collection;
        //   288: astore          destination$iv$iv
        //   290: aload_3         /* $receiver$iv$iv */
        //   291: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   296: astore          5
        //   298: aload           5
        //   300: invokeinterface java/util/Iterator.hasNext:()Z
        //   305: ifeq            355
        //   308: aload           5
        //   310: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   315: astore          element$iv$iv
        //   317: aload           element$iv$iv
        //   319: checkcast       Ljava/util/List;
        //   322: astore          it
        //   324: aload           it
        //   326: invokeinterface java/util/List.size:()I
        //   331: ifle            338
        //   334: iconst_1       
        //   335: goto            339
        //   338: iconst_0       
        //   339: ifeq            298
        //   342: aload           destination$iv$iv
        //   344: aload           element$iv$iv
        //   346: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   351: pop            
        //   352: goto            298
        //   355: aload           destination$iv$iv
        //   357: checkcast       Ljava/util/List;
        //   360: checkcast       Ljava/lang/Iterable;
        //   363: astore_2       
        //   364: new             Ljava/util/ArrayList;
        //   367: dup            
        //   368: invokespecial   java/util/ArrayList.<init>:()V
        //   371: checkcast       Ljava/util/List;
        //   374: astore_3       
        //   375: nop            
        //   376: aload_3         /* initial$iv */
        //   377: astore          accumulator$iv
        //   379: aload_2         /* $receiver$iv */
        //   380: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   385: astore          5
        //   387: aload           5
        //   389: invokeinterface java/util/Iterator.hasNext:()Z
        //   394: ifeq            445
        //   397: aload           5
        //   399: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   404: astore          element$iv
        //   406: aload           accumulator$iv
        //   408: aload           element$iv
        //   410: checkcast       Ljava/util/List;
        //   413: astore          7
        //   415: astore          slots
        //   417: aload           slots
        //   419: astore          9
        //   421: aload           9
        //   423: astore          $noName_0
        //   425: aload           slots
        //   427: aload           it
        //   429: checkcast       Ljava/util/Collection;
        //   432: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   437: pop            
        //   438: aload           9
        //   440: astore          accumulator$iv
        //   442: goto            387
        //   445: aload           accumulator$iv
        //   447: areturn        
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer<*>;)Ljava/util/List<Lnet/minecraft/inventory/Slot;>;
        //    StackMapTable: 00 0C FF 00 33 00 06 07 00 02 07 05 61 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 33 1F 27 25 34 1F FD 00 27 07 01 C6 07 01 C4 40 01 F9 00 0F FF 00 1F 00 06 07 00 02 07 05 61 07 01 A0 07 01 C4 07 01 C4 07 01 B3 00 00 39
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean getAllowRedstoneControl() {
        return true;
    }
    
    @NotNull
    @Override
    public final RedstoneControl getRedstoneControl() {
        return this.redstoneSetting;
    }
    
    public final void setRedstoneControl(@NotNull final RedstoneControl value) {
        Intrinsics.checkParameterIsNotNull((Object)value, "value");
        if (TeslaCoreLib.INSTANCE.isClientSide() && this.field_145850_b != null && this.field_174879_c != null) {
            final NBTTagCompound message = this.setupSpecialNBTMessage("REDSTONE_CONTROL");
            message.func_74778_a("setting", value.name());
            this.sendToServer(message);
        }
        else {
            SyncTileEntity.partialSync$default((SyncTileEntity)this, "redstone", false, 2, (Object)null);
        }
        this.redstoneSetting = value;
    }
    
    @Override
    public final void toggleRedstoneControl() {
        this.setRedstoneControl(this.redstoneSetting.getNext());
    }
    
    public boolean canBePaused() {
        return true;
    }
    
    public final boolean isPaused() {
        return this.canBePaused() && this.paused;
    }
    
    public final void togglePause() {
        if (!this.canBePaused()) {
            return;
        }
        this.paused = !this.isPaused();
        if (this.func_145831_w() != null) {
            if (TeslaCoreLib.INSTANCE.isClientSide()) {
                final NBTTagCompound nbt = this.setupSpecialNBTMessage("PAUSE_MACHINE");
                nbt.func_74757_a("pause", this.isPaused());
                this.sendToServer(nbt);
            }
            else {
                this.notifyNeighbours();
                SyncTileEntity.partialSync$default((SyncTileEntity)this, "paused", false, 2, (Object)null);
            }
        }
    }
    
    public final void onBlockBroken() {
        if (!this.wasPickedUpInItemStack) {
            this.processBlockBroken();
        }
    }
    
    protected final void processBlockBroken() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //     5: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getSlots:()I
        //     8: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    11: checkcast       Ljava/lang/Iterable;
        //    14: astore_1       
        //    15: nop            
        //    16: aload_1         /* $receiver$iv */
        //    17: astore_2       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: aload_1         /* $receiver$iv */
        //    23: bipush          10
        //    25: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    28: invokespecial   java/util/ArrayList.<init>:(I)V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore_3        /* destination$iv$iv */
        //    35: aload_2         /* $receiver$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          4
        //    43: aload           4
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            94
        //    53: aload           4
        //    55: checkcast       Lkotlin/collections/IntIterator;
        //    58: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    61: istore          item$iv$iv
        //    63: aload_3         /* destination$iv$iv */
        //    64: iload           item$iv$iv
        //    66: istore          6
        //    68: astore          10
        //    70: aload_0         /* this */
        //    71: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.itemHandler:Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;
        //    74: iload           it
        //    76: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    79: astore          11
        //    81: aload           10
        //    83: aload           11
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            43
        //    94: aload_3         /* destination$iv$iv */
        //    95: checkcast       Ljava/util/List;
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore_1       
        //   102: nop            
        //   103: aload_1         /* $receiver$iv */
        //   104: astore_2       
        //   105: new             Ljava/util/ArrayList;
        //   108: dup            
        //   109: invokespecial   java/util/ArrayList.<init>:()V
        //   112: checkcast       Ljava/util/Collection;
        //   115: astore_3        /* destination$iv$iv */
        //   116: aload_2         /* $receiver$iv$iv */
        //   117: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   122: astore          4
        //   124: aload           4
        //   126: invokeinterface java/util/Iterator.hasNext:()Z
        //   131: ifeq            170
        //   134: aload           4
        //   136: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   141: astore          element$iv$iv
        //   143: aload           element$iv$iv
        //   145: checkcast       Lnet/minecraft/item/ItemStack;
        //   148: astore          it
        //   150: aload           it
        //   152: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   155: ifne            124
        //   158: aload_3         /* destination$iv$iv */
        //   159: aload           element$iv$iv
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            124
        //   170: aload_3         /* destination$iv$iv */
        //   171: checkcast       Ljava/util/List;
        //   174: checkcast       Ljava/lang/Iterable;
        //   177: astore_1       
        //   178: nop            
        //   179: aload_1         /* $receiver$iv */
        //   180: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   185: astore_2       
        //   186: aload_2        
        //   187: invokeinterface java/util/Iterator.hasNext:()Z
        //   192: ifeq            266
        //   195: aload_2        
        //   196: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   201: astore_3        /* element$iv */
        //   202: aload_3         /* element$iv */
        //   203: checkcast       Lnet/minecraft/item/ItemStack;
        //   206: astore          it
        //   208: aload_0         /* this */
        //   209: invokevirtual   net/ndrei/teslacorelib/tileentities/SidedTileEntity.func_145831_w:()Lnet/minecraft/world/World;
        //   212: aload_0         /* this */
        //   213: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.field_174879_c:Lnet/minecraft/util/math/BlockPos;
        //   216: dup            
        //   217: ldc_w           "pos"
        //   220: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   223: invokevirtual   net/minecraft/util/math/BlockPos.func_177958_n:()I
        //   226: i2d            
        //   227: aload_0         /* this */
        //   228: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.field_174879_c:Lnet/minecraft/util/math/BlockPos;
        //   231: dup            
        //   232: ldc_w           "pos"
        //   235: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   238: invokevirtual   net/minecraft/util/math/BlockPos.func_177956_o:()I
        //   241: i2d            
        //   242: aload_0         /* this */
        //   243: getfield        net/ndrei/teslacorelib/tileentities/SidedTileEntity.field_174879_c:Lnet/minecraft/util/math/BlockPos;
        //   246: dup            
        //   247: ldc_w           "pos"
        //   250: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   253: invokevirtual   net/minecraft/util/math/BlockPos.func_177952_p:()I
        //   256: i2d            
        //   257: aload           it
        //   259: invokestatic    net/minecraft/inventory/InventoryHelper.func_180173_a:(Lnet/minecraft/world/World;DDDLnet/minecraft/item/ItemStack;)V
        //   262: nop            
        //   263: goto            186
        //   266: nop            
        //   267: return         
        //    StackMapTable: 00 06 FF 00 2B 00 05 07 00 02 07 01 A0 07 01 A0 07 01 AB 07 01 B3 00 00 32 1D 2D FF 00 0F 00 05 07 00 02 07 01 A0 07 01 B3 07 01 C6 07 01 C6 00 00 FB 00 4F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final EntityItem spawnItemFromFrontSide(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final BlockPos func_177972_a;
        final BlockPos spawnPos = func_177972_a = this.field_174879_c.func_177972_a(this.getFacing());
        Intrinsics.checkExpressionValueIsNotNull((Object)func_177972_a, "spawnPos");
        return spawnItem$default(this, stack, func_177972_a, false, 4, (Object)null);
    }
    
    @JvmOverloads
    @Nullable
    public final EntityItem spawnItem(@NotNull final ItemStack stack, @NotNull final BlockPos spawnPos, final boolean forced) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        Intrinsics.checkParameterIsNotNull((Object)spawnPos, "spawnPos");
        if ((!forced && !TeslaCoreLib.INSTANCE.getConfig().allowMachinesToSpawnItems()) || stack.func_190926_b() || this.func_145831_w().field_72995_K) {
            return null;
        }
        final EntityItem entity = new EntityItem(this.func_145831_w(), spawnPos.func_177958_n() + 0.5, spawnPos.func_177956_o() + 0.5, spawnPos.func_177952_p() + 0.5, stack);
        this.func_145831_w().func_72838_d((Entity)entity);
        return entity;
    }
    
    @JvmOverloads
    @Nullable
    public final EntityItem spawnItem(@NotNull final ItemStack stack, @NotNull final BlockPos spawnPos) {
        return spawnItem$default(this, stack, spawnPos, false, 4, (Object)null);
    }
    
    @Override
    public final void func_73660_a() {
        if (!this.isPaused() && (!this.getAllowRedstoneControl() || this.redstoneSetting.canRun((Function0<Integer>)new SidedTileEntity$update.SidedTileEntity$update$1(this)))) {
            this.innerUpdate();
            this.processImmediateInventories();
        }
        super.func_73660_a();
    }
    
    protected abstract void innerUpdate();
    
    protected SidedTileEntity(final int entityTypeId) {
        super(entityTypeId);
        this.redstoneSetting = RedstoneControl.AlwaysActive;
        this.fakeSyncTarget = new SidedTileEntity$fakeSyncTarget.SidedTileEntity$fakeSyncTarget$1(this);
        this.sideConfig = new SidedItemHandlerConfig() {
            final /* synthetic */ SidedTileEntity this$0;
            
            @Override
            protected void updated() {
                SyncTileEntity.partialSync$default((SyncTileEntity)this.this$0, "side_config", false, 2, (Object)null);
                this.this$0.notifyNeighbours();
            }
        };
        SyncTileEntity.registerSyncListPart$default((SyncTileEntity)this, "side_config", (INBTSerializable)this.sideConfig, (SyncProviderLevel)null, 4, (Object)null);
        this.itemHandler = new SidedItemHandler(this.sideConfig);
        this.fluidHandler = new SidedFluidHandler(this.sideConfig, this);
        this.registerSyncTagPart("fluids", (INBTSerializable<NBTTagCompound>)this.fluidHandler, this.getDefaultFluidSyncLevel());
        SyncTileEntity.registerSyncStringPart$default((SyncTileEntity)this, "redstone", (Consumer)new Consumer<NBTTagString>() {
            final /* synthetic */ SidedTileEntity this$0;
            
            @Override
            public final void accept(@NotNull final NBTTagString it) {
                Intrinsics.checkParameterIsNotNull((Object)it, "it");
                final SidedTileEntity this$0 = this.this$0;
                final String func_150285_a_ = it.func_150285_a_();
                Intrinsics.checkExpressionValueIsNotNull((Object)func_150285_a_, "it.string");
                SidedTileEntity.access$setRedstoneSetting$p(this$0, RedstoneControl.valueOf(func_150285_a_));
            }
        }, (Supplier)new Supplier<NBTTagString>() {
            final /* synthetic */ SidedTileEntity this$0;
            
            @NotNull
            @Override
            public final NBTTagString get() {
                return new NBTTagString(SidedTileEntity.access$getRedstoneSetting$p(this.this$0).name());
            }
        }, (SyncProviderLevel)null, 8, (Object)null);
        SyncTileEntity.registerSyncBytePart$default((SyncTileEntity)this, "paused", (Consumer)new Consumer<NBTTagByte>() {
            final /* synthetic */ SidedTileEntity this$0;
            
            @Override
            public final void accept(@NotNull final NBTTagByte it) {
                Intrinsics.checkParameterIsNotNull((Object)it, "it");
                SidedTileEntity.access$setPaused$p(this.this$0, this.this$0.canBePaused() && it.func_150290_f() != (byte)0);
            }
        }, (Supplier)new Supplier<NBTTagByte>() {
            final /* synthetic */ SidedTileEntity this$0;
            
            @NotNull
            @Override
            public final NBTTagByte get() {
                return new NBTTagByte((byte)(SidedTileEntity.access$getPaused$p(this.this$0) ? 1 : 0));
            }
        }, (SyncProviderLevel)null, 8, (Object)null);
        this.initializeInventories();
        this.ensureFluidItems();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @NotNull
    public static final /* synthetic */ RedstoneControl access$getRedstoneSetting$p(final SidedTileEntity $this) {
        return $this.redstoneSetting;
    }
    
    public static final /* synthetic */ void access$setRedstoneSetting$p(final SidedTileEntity $this, @NotNull final RedstoneControl <set-?>) {
        $this.redstoneSetting = <set-?>;
    }
    
    public static final /* synthetic */ boolean access$getPaused$p(final SidedTileEntity $this) {
        return $this.paused;
    }
    
    public static final /* synthetic */ void access$setPaused$p(final SidedTileEntity $this, final boolean <set-?>) {
        $this.paused = <set-?>;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity$Companion;", "", "()V", "SYNC_FLUIDS", "", "SYNC_FLUID_ITEMS", "SYNC_IS_PAUSED", "SYNC_REDSTONE_CONTROL", "SYNC_SIDE_CONFIG", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
