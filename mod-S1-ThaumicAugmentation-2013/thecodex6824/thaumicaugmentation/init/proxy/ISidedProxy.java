// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init.proxy;

import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;
import net.minecraft.util.math.Vec3d;
import java.util.function.Function;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.ITARenderHelper;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;

public interface ISidedProxy
{
    IAnimationStateMachine loadASM(final ResourceLocation p0, final ImmutableMap<String, ITimeValue> p1);
    
    ITARenderHelper getRenderHelper();
    
    IWardStorage createWardStorageInstance(final World p0);
    
    void handlePacketClient(final IMessage p0, final MessageContext p1);
    
    void handlePacketServer(final IMessage p0, final MessageContext p1);
    
    Container getServerGUIElement(final int p0, final EntityPlayer p1, final World p2, final int p3, final int p4, final int p5);
    
    Object getClientGUIElement(final int p0, final EntityPlayer p1, final World p2, final int p3, final int p4, final int p5);
    
    Object getSealContainer(final World p0, final EntityPlayer p1, final BlockPos p2, final EnumFacing p3, final ISealEntity p4);
    
    Object getSealGUI(final World p0, final EntityPlayer p1, final BlockPos p2, final EnumFacing p3, final ISealEntity p4);
    
    void registerRenderableImpetusNode(final IImpetusNode p0);
    
    boolean deregisterRenderableImpetusNode(final IImpetusNode p0);
    
    boolean isOpenToLAN();
    
    boolean isSingleplayer();
    
    boolean isElytraBoostKeyDown();
    
    boolean isPvPEnabled();
    
    boolean isEntityClientPlayer(final Entity p0);
    
    boolean isEntityRenderView(final Entity p0);
    
    float getPartialTicks();
    
    ISoundHandle playSpecialSound(final SoundEvent p0, final SoundCategory p1, final Function<Vec3d, Vec3d> p2, final float p3, final float p4, final float p5, final float p6, final float p7, final boolean p8, final int p9);
    
    void preInit();
    
    void init();
    
    void postInit();
}
