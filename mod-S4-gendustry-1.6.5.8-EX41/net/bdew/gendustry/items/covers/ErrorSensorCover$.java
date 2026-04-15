// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.bdew.lib.items.BaseItemMixin;
import net.bdew.lib.items.BaseItemMixin$class;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import scala.Some;
import net.bdew.lib.data.mixins.DataSlotOption;
import scala.Function0;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.helpers.ChatHelper;
import scala.collection.Seq;
import net.minecraft.util.text.ITextComponent;
import scala.Predef$;
import net.bdew.lib.helpers.ChatHelper$;
import net.minecraft.entity.player.EntityPlayerMP;
import scala.runtime.NonLocalReturnControl;
import scala.Function1;
import net.bdew.lib.Misc$;
import net.minecraft.nbt.NBTTagCompound;
import scala.None$;
import scala.Option;
import forestry.api.core.IErrorLogicSource;
import net.bdew.lib.covers.ItemCover$class;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.lib.covers.ItemCover;
import net.bdew.lib.items.BaseItem;

public final class ErrorSensorCover$ extends BaseItem implements ItemCover
{
    public static final ErrorSensorCover$ MODULE$;
    
    static {
        new ErrorSensorCover$();
    }
    
    public void tickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        ItemCover$class.tickCover((ItemCover)this, te, side, cover);
    }
    
    public boolean isCoverTicking() {
        return false;
    }
    
    public boolean isValidTile(final TileCoverable te, final EnumFacing side, final ItemStack stack) {
        return te instanceof IErrorLogicSource;
    }
    
    public Option<ErrorSensor> getErrorSensor(final ItemStack stack) {
        return (Option<ErrorSensor>)(stack.func_77942_o() ? ErrorSensors$.MODULE$.idMap().get((Object)stack.func_77978_p().func_74779_i("sensor")) : None$.MODULE$);
    }
    
    public ItemStack setErrorSensor(final ItemStack stack, final ErrorSensor sensor) {
        final ItemStack copy = stack.func_77946_l();
        if (!copy.func_77942_o()) {
            copy.func_77982_d(new NBTTagCompound());
        }
        copy.func_77978_p().func_74778_a("sensor", sensor.id());
        return copy;
    }
    
    public ItemStack clearErrorSensor(final ItemStack stack) {
        final ItemStack copy = stack.func_77946_l();
        if (copy.func_77942_o()) {
            copy.func_77982_d((NBTTagCompound)null);
        }
        return copy;
    }
    
    public boolean isEmittingSignal(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        final Object o = new Object();
        boolean value$mcZ$sp;
        try {
            Misc$.MODULE$.asInstanceOpt((Object)te, (Class)IErrorLogicSource.class).foreach((Function1)new ErrorSensorCover$$anonfun$isEmittingSignal.ErrorSensorCover$$anonfun$isEmittingSignal$1(cover, o));
            value$mcZ$sp = false;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            value$mcZ$sp = nonLocalReturnControl.value$mcZ$sp();
        }
        return value$mcZ$sp;
    }
    
    public ItemStack onInstall(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayerMP player) {
        final ErrorSensor sensor = (ErrorSensor)ErrorSensors$.MODULE$.sensors().head();
        player.func_145747_a((ITextComponent)ChatHelper$.MODULE$.L("gendustry.cover.error.message", (Seq)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[] { ChatHelper$.MODULE$.pimpITextComponent((ITextComponent)ChatHelper$.MODULE$.L(sensor.getUnLocalizedName(), (Seq)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[0]))).setColor(ChatHelper.ChatHelper$Color$.MODULE$.YELLOW()) })));
        player.func_145747_a((ITextComponent)ChatHelper$.MODULE$.L("gendustry.cover.error.hint", (Seq)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[0])));
        return this.setErrorSensor(cover, sensor);
    }
    
    public ItemStack onRemove(final ItemStack cover) {
        return this.clearErrorSensor(cover);
    }
    
    public boolean clickCover(final TileCoverable te, final EnumFacing side, final ItemStack cover, final EntityPlayer player) {
        if (player.field_71071_by.func_70448_g().func_190926_b()) {
            if (!player.field_70170_p.field_72995_K) {
                final ErrorSensor current = (ErrorSensor)this.getErrorSensor(cover).getOrElse((Function0)new ErrorSensorCover$$anonfun.ErrorSensorCover$$anonfun$3());
                final ErrorSensor next = (ErrorSensor)Misc$.MODULE$.nextInSeq((Seq)ErrorSensors$.MODULE$.sensors(), (Object)current);
                ((DataSlotOption)te.covers().apply((Object)side)).$colon$eq((Option)new Some((Object)this.setErrorSensor(cover, next)));
                te.onCoversChanged();
                player.func_145747_a((ITextComponent)ChatHelper$.MODULE$.L("gendustry.cover.error.message", (Seq)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[] { ChatHelper$.MODULE$.pimpITextComponent((ITextComponent)ChatHelper$.MODULE$.L(next.getUnLocalizedName(), (Seq)Predef$.MODULE$.wrapRefArray((Object[])new ITextComponent[0]))).setColor(ChatHelper.ChatHelper$Color$.MODULE$.YELLOW()) })));
                te.getWorldObject().func_190524_a(((TileEntity)te).func_174877_v().func_177972_a(side), ((TileEntity)te).func_145838_q(), ((TileEntity)te).func_174877_v());
            }
            return true;
        }
        return false;
    }
    
    public ItemStack getDisplayItem(final TileCoverable te, final EnumFacing side, final ItemStack cover) {
        return this.isEmittingSignal(te, side, cover) ? new ItemStack((Item)this, 1, 1) : cover;
    }
    
    public void registerItemModels() {
        BaseItemMixin$class.registerItemModels((BaseItemMixin)this);
        ModelLoader.setCustomModelResourceLocation((Item)this, 1, new ModelResourceLocation(new ResourceLocation("gendustry", "error_sensor_cover_on"), "inventory"));
    }
    
    private ErrorSensorCover$() {
        super("error_sensor_cover");
        ItemCover$class.$init$((ItemCover)(MODULE$ = this));
    }
}
