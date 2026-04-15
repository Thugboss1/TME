// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.event;

import thecodex6824.thaumicaugmentation.api.graph.INode;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalNotification;
import net.minecraft.tileentity.TileEntity;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.entity.player.EntityPlayer;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import java.util.Collection;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.api.item.CapabilityImpetusLinker;
import thecodex6824.thaumicaugmentation.api.item.IImpetusLinker;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.client.ImpetusRenderingManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import thecodex6824.thaumicaugmentation.client.shader.TAShaders;
import thecodex6824.thaumicaugmentation.client.shader.TAShaderManager;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.client.renderer.GlStateManager;
import javax.vecmath.Vector4d;
import thecodex6824.thaumicaugmentation.common.block.trait.INoBlockOutline;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import java.util.List;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thecodex6824.thaumicaugmentation.common.item.trait.IElytraCompat;
import baubles.api.BaubleType;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.model.ModelBiped;
import javax.annotation.Nullable;
import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thaumcraft.api.casters.ICaster;
import net.minecraft.util.EnumHand;
import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.audio.ISound;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.client.sound.SoundHandleSpecialSound;
import net.minecraft.util.SoundCategory;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thecodex6824.thaumicaugmentation.api.util.RaytraceHelper;
import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import net.minecraft.client.Minecraft;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import java.util.ArrayList;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import thecodex6824.thaumicaugmentation.client.fx.FXImpulseBeam;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.cache.Cache;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation", value = { Side.CLIENT })
public class RenderEventHandler
{
    private static final Cache<Integer, Boolean> CAST_CACHE;
    private static final Cache<EntityLivingBase, FXImpulseBeam> IMPULSE_CACHE;
    private static final Object2LongOpenHashMap<DimensionalBlockPos[]> TRANSACTIONS;
    private static final Object2IntOpenHashMap<DimensionalBlockPos> FRAME_COLORS;
    private static boolean renderShaders;
    private static final ArrayList<ArrayList<IShaderRenderingCallback>> SHADER_RENDERS;
    private static final double TRANSACTION_DURATION = 60.0;
    private static NonNullList<ItemStack> tempArmor;
    
    public static void onEntityCast(final int id) {
        if (TAConfig.gauntletCastAnimation.getValue()) {
            RenderEventHandler.CAST_CACHE.put((Object)id, (Object)true);
        }
    }
    
    public static void onImpetusTransaction(final DimensionalBlockPos[] positions) {
        RenderEventHandler.TRANSACTIONS.put((Object)positions, Minecraft.func_71410_x().field_71441_e.func_82737_E());
    }
    
    public static void onRenderShaderTile(final ShaderType type, final IShaderRenderingCallback tile) {
        RenderEventHandler.SHADER_RENDERS.get(type.getIndex()).add(tile);
        RenderEventHandler.renderShaders = true;
    }
    
    public static void onImpulseBeam(final EntityLivingBase entity, final boolean stop) {
        if (stop) {
            final FXImpulseBeam beam = (FXImpulseBeam)RenderEventHandler.IMPULSE_CACHE.getIfPresent((Object)entity);
            if (beam != null) {
                beam.func_187112_i();
            }
            RenderEventHandler.IMPULSE_CACHE.invalidate((Object)entity);
        }
        else {
            FXImpulseBeam beam = (FXImpulseBeam)RenderEventHandler.IMPULSE_CACHE.getIfPresent((Object)entity);
            if (beam == null) {
                final Vec3d dest = RaytraceHelper.raytracePosition(entity, TAConfig.cannonBeamRange.getValue());
                beam = new FXImpulseBeam(entity.func_130014_f_(), entity, dest.field_72450_a, dest.field_72448_b, dest.field_72449_c, 0.35f, 0.35f, 0.65f, Integer.MAX_VALUE);
                beam.setPulse(true);
                beam.setFollowOwner(true);
                beam.setImpactTicks(Integer.MAX_VALUE);
                beam.setEndsLoop(true);
                RenderEventHandler.IMPULSE_CACHE.put((Object)entity, (Object)beam);
                ParticleEngine.addEffect(entity.func_130014_f_(), (Particle)beam);
                final int id = entity.func_145782_y();
                final ISoundHandle handle = ThaumicAugmentation.proxy.playSpecialSound(TASounds.IMPULSE_CANNON_BEAM_LOOP, SoundCategory.PLAYERS, old -> {
                    final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(id);
                    if (e != null && !e.field_70128_L && RenderEventHandler.IMPULSE_CACHE.getIfPresent((Object)e) != null) {
                        return e.func_174791_d();
                    }
                    else {
                        return null;
                    }
                }, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v, 0.01f, 1.0f, true, 0);
                if (handle instanceof SoundHandleSpecialSound) {
                    final SoundHandleSpecialSound s = (SoundHandleSpecialSound)handle;
                    s.setFadeIn(40);
                    if (ThaumicAugmentation.proxy.isEntityRenderView((Entity)entity)) {
                        s.setAttenuationType(ISound.AttenuationType.NONE);
                    }
                }
            }
        }
    }
    
    @Nullable
    private static EnumHand findCaster(final EntityLivingBase entity) {
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack stack = entity.func_184586_b(hand);
            if (stack.func_77973_b() instanceof ICaster) {
                return hand;
            }
            if (stack.func_77973_b() == TAItems.MORPHIC_TOOL) {
                final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
                if (tool != null) {
                    final EnumAction action = tool.getDisplayStack().func_77975_n();
                    if (tool.getFunctionalStack().func_77973_b() instanceof ICaster && (action == EnumAction.NONE || action == EnumAction.BOW)) {
                        return hand;
                    }
                }
            }
        }
        return null;
    }
    
    @Nullable
    private static EnumHand findImpulseCannon(final EntityLivingBase entity) {
        ItemStack stack = entity.func_184614_ca();
        if (stack.func_77973_b() == TAItems.IMPULSE_CANNON) {
            return EnumHand.MAIN_HAND;
        }
        stack = entity.func_184592_cb();
        if (stack.func_77973_b() == TAItems.IMPULSE_CANNON) {
            return EnumHand.OFF_HAND;
        }
        return null;
    }
    
    public static void onRotationAngles(final ModelBiped model, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            final EntityLivingBase living = (EntityLivingBase)entity;
            if (TAConfig.gauntletCastAnimation.getValue() && RenderEventHandler.CAST_CACHE.getIfPresent((Object)living.func_145782_y()) != null) {
                final EnumHand hand = findCaster(living);
                if (hand != null && model instanceof ModelBiped) {
                    EnumHandSide side = living.func_184591_cq();
                    if (hand == EnumHand.OFF_HAND) {
                        side = side.func_188468_a();
                    }
                    if (side == EnumHandSide.RIGHT) {
                        model.field_178723_h.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                        model.field_178723_h.field_78796_g = model.field_78116_c.field_78796_g;
                        model.field_178723_h.field_78808_h = model.field_78116_c.field_78808_h;
                    }
                    else {
                        model.field_178724_i.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                        model.field_178724_i.field_78796_g = model.field_78116_c.field_78796_g;
                        model.field_178724_i.field_78808_h = model.field_78116_c.field_78808_h;
                    }
                    return;
                }
            }
            final EnumHand hand = findImpulseCannon(living);
            if (hand != null) {
                final EnumHand oppositeHand = (hand == EnumHand.MAIN_HAND) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
                EnumHandSide side2 = living.func_184591_cq();
                if (hand == EnumHand.OFF_HAND) {
                    side2 = side2.func_188468_a();
                }
                if (side2 == EnumHandSide.RIGHT) {
                    model.field_178723_h.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                    model.field_178723_h.field_78796_g = model.field_78116_c.field_78796_g;
                    model.field_178723_h.field_78808_h = model.field_78116_c.field_78808_h;
                    if (living.func_184586_b(oppositeHand).func_190926_b()) {
                        model.field_178724_i.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                        model.field_178724_i.field_78796_g = model.field_78116_c.field_78796_g + 0.62831855f;
                        model.field_178724_i.field_78808_h = model.field_78116_c.field_78808_h;
                    }
                }
                else {
                    model.field_178724_i.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                    model.field_178724_i.field_78796_g = model.field_78116_c.field_78796_g;
                    model.field_178724_i.field_78808_h = model.field_78116_c.field_78808_h;
                    if (living.func_184586_b(oppositeHand).func_190926_b()) {
                        model.field_178723_h.field_78795_f = -1.5707963f + model.field_78116_c.field_78795_f;
                        model.field_178723_h.field_78796_g = model.field_78116_c.field_78796_g - 0.62831855f;
                        model.field_178723_h.field_78808_h = model.field_78116_c.field_78808_h;
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onRenderPlayerSpecials(final RenderPlayerEvent.Specials.Pre event) {
        final IBaublesItemHandler baubles = (IBaublesItemHandler)event.getEntityPlayer().getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
        if (baubles != null) {
            final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
            if (stack.func_77973_b() instanceof IElytraCompat) {
                event.setRenderCape(false);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRenderLivingPre(final RenderLivingEvent.Pre<EntityLivingBase> event) {
        final List<ItemStack> armor = MorphicArmorHelper.getArmorInventory(event.getEntity());
        for (int i = 0; i < armor.size(); ++i) {
            final ItemStack s = armor.get(i);
            final ItemStack disp = MorphicArmorHelper.getMorphicArmor(s);
            if (!disp.func_190926_b()) {
                RenderEventHandler.tempArmor.set(i, (Object)s);
                armor.set(i, disp);
            }
        }
    }
    
    private static void restoreArmor(final EntityLivingBase entity) {
        final List<ItemStack> armor = MorphicArmorHelper.getArmorInventory(entity);
        for (int i = 0; i < armor.size(); ++i) {
            final ItemStack s = (ItemStack)RenderEventHandler.tempArmor.get(i);
            if (!s.func_190926_b()) {
                armor.set(i, s);
                RenderEventHandler.tempArmor.set(i, (Object)ItemStack.field_190927_a);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void onRenderLivingPreCheck(final RenderLivingEvent.Pre<EntityLivingBase> event) {
        if (event.isCanceled()) {
            restoreArmor(event.getEntity());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    public static void onRenderLivingPost(final RenderLivingEvent.Post<EntityLivingBase> event) {
        restoreArmor(event.getEntity());
    }
    
    @SubscribeEvent
    public static void onRenderBlockOutline(final DrawBlockHighlightEvent event) {
        if (event.getTarget().func_178782_a() != null && event.getPlayer().func_130014_f_().func_180495_p(event.getTarget().func_178782_a()).func_177230_c() instanceof INoBlockOutline) {
            event.setCanceled(true);
        }
    }
    
    private static Vec3d rotate(final Vec3d input, final double angle, final Vec3d axis) {
        final double sin = Math.sin(angle * 0.5);
        final Vector4d vec = new Vector4d(axis.field_72450_a * sin, axis.field_72448_b * sin, axis.field_72449_c * sin, Math.cos(angle * 0.5));
        final double d = -vec.x * input.field_72450_a - vec.y * input.field_72448_b - vec.z * input.field_72449_c;
        final double d2 = vec.w * input.field_72450_a + vec.y * input.field_72449_c - vec.z * input.field_72448_b;
        final double d3 = vec.w * input.field_72448_b - vec.x * input.field_72449_c + vec.z * input.field_72450_a;
        final double d4 = vec.w * input.field_72449_c + vec.x * input.field_72448_b - vec.y * input.field_72450_a;
        return new Vec3d(d2 * vec.w - d * vec.x - d3 * vec.z + d4 * vec.y, d3 * vec.w - d * vec.y + d2 * vec.z - d4 * vec.x, d4 * vec.w - d * vec.z - d2 * vec.y + d3 * vec.x);
    }
    
    private static void renderNormalBeam(final Entity rv, final float partial, final Vec3d from, final Vec3d to) {
        final Vec3d se = to.func_178788_d(from);
        final Vec3d axis = ((se.field_72449_c == 0.0) ? new Vec3d(se.field_72448_b, -se.field_72450_a, 0.0) : new Vec3d(0.0, se.field_72449_c, -se.field_72448_b)).func_72432_b();
        final double dist = from.func_72438_d(to);
        final double offset = rv.field_70173_aa % 100 / 100.0 + partial / 100.0;
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.BEAM);
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        double angle = 0.0;
        for (int i = 0; i < 4; ++i) {
            final Vec3d perpendicular = rotate(axis, angle, se).func_72432_b().func_186678_a(0.0625);
            final Vec3d p1 = from.func_178787_e(perpendicular);
            final Vec3d p2 = to.func_178787_e(perpendicular);
            final Vec3d p3 = to.func_178788_d(perpendicular);
            final Vec3d p4 = from.func_178788_d(perpendicular);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c).func_187315_a(1.0 - offset, 0.0).func_181666_a(0.4f, 0.4f, 0.5f, 0.65f).func_181675_d();
            buffer.func_181662_b(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c).func_187315_a(dist - offset, 0.0).func_181666_a(0.4f, 0.4f, 0.5f, 0.65f).func_181675_d();
            buffer.func_181662_b(p3.field_72450_a, p3.field_72448_b, p3.field_72449_c).func_187315_a(dist - offset, 1.0).func_181666_a(0.4f, 0.4f, 0.5f, 0.65f).func_181675_d();
            buffer.func_181662_b(p4.field_72450_a, p4.field_72448_b, p4.field_72449_c).func_187315_a(1.0 - offset, 1.0).func_181666_a(0.4f, 0.4f, 0.5f, 0.65f).func_181675_d();
            t.func_78381_a();
            angle += 0.1308996938995747;
        }
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    private static void renderStrongLaser(final Entity rv, final float partial, final Vec3d eyePos, final Vec3d from, final Vec3d to, final double factor) {
        final Vec3d se = to.func_178788_d(from);
        final Vec3d axis = ((se.field_72449_c == 0.0) ? new Vec3d(se.field_72448_b, -se.field_72450_a, 0.0) : new Vec3d(0.0, se.field_72449_c, -se.field_72448_b)).func_72432_b();
        final double dist = from.func_72438_d(to);
        final double offset = rv.field_70173_aa % 100 / 100.0 + partial / 100.0;
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.LASER);
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        double angle = 0.0;
        for (int i = 0; i < 4; ++i) {
            final Vec3d perpendicular = rotate(axis, angle, se).func_72432_b().func_186678_a(0.4275);
            final Vec3d p1 = from.func_178787_e(perpendicular);
            final Vec3d p2 = to.func_178787_e(perpendicular);
            final Vec3d p3 = to.func_178788_d(perpendicular);
            final Vec3d p4 = from.func_178788_d(perpendicular);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c).func_187315_a(1.0 - offset, 0.0).func_181666_a(0.35f, 0.35f, 0.5f, (float)factor).func_181675_d();
            buffer.func_181662_b(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c).func_187315_a(dist - offset, 0.0).func_181666_a(0.35f, 0.35f, 0.5f, (float)factor).func_181675_d();
            buffer.func_181662_b(p3.field_72450_a, p3.field_72448_b, p3.field_72449_c).func_187315_a(dist - offset, 1.0).func_181666_a(0.35f, 0.35f, 0.5f, (float)factor).func_181675_d();
            buffer.func_181662_b(p4.field_72450_a, p4.field_72448_b, p4.field_72449_c).func_187315_a(1.0 - offset, 1.0).func_181666_a(0.35f, 0.35f, 0.5f, (float)factor).func_181675_d();
            t.func_78381_a();
            angle += 0.7853981633974483;
        }
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    private static void renderCubeFrame(final Entity rv, final float partial, final Vec3d eyePos, final BlockPos blockPosition, final AxisAlignedBB cube, final float r, final float g, final float b, final float a) {
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        final Vec3d pos = new Vec3d((Vec3i)blockPosition);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.FRAME);
        final Tessellator t = Tessellator.func_178181_a();
        final BufferBuilder buffer = t.func_178180_c();
        buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b + 1.0, pos.field_72449_c + 1.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b + 1.0, pos.field_72449_c + 1.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c + 1.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b, pos.field_72449_c + 1.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b, pos.field_72449_c).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b + 1.0, pos.field_72449_c + 1.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b + 1.0, pos.field_72449_c).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b + 1.0, pos.field_72449_c + 1.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b + 1.0, pos.field_72449_c).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c + 1.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b, pos.field_72449_c).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a, pos.field_72448_b + 1.0, pos.field_72449_c).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        buffer.func_181662_b(pos.field_72450_a + 1.0, pos.field_72448_b + 1.0, pos.field_72449_c).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        t.func_78381_a();
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
    }
    
    public static void onRenderEntities(final int pass) {
        if (pass == 0) {
            final float pt = (ThaumicAugmentation.proxy.isSingleplayer() && Minecraft.func_71410_x().func_147113_T()) ? 0.0f : Minecraft.func_71410_x().func_184121_ak();
            final Entity rv = (Entity)((Minecraft.func_71410_x().func_175606_aa() != null) ? Minecraft.func_71410_x().func_175606_aa() : Minecraft.func_71410_x().field_71439_g);
            final double rX = rv.field_70142_S + (rv.field_70165_t - rv.field_70142_S) * pt;
            final double rY = rv.field_70137_T + (rv.field_70163_u - rv.field_70137_T) * pt;
            final double rZ = rv.field_70136_U + (rv.field_70161_v - rv.field_70136_U) * pt;
            if (RenderEventHandler.renderShaders) {
                GlStateManager.func_179140_f();
                GlStateManager.func_179089_o();
                for (final ShaderType type : ShaderType.values()) {
                    final ArrayList<IShaderRenderingCallback> toRender = RenderEventHandler.SHADER_RENDERS.get(type.getIndex());
                    if (!toRender.isEmpty()) {
                        switch (type.getIndex()) {
                            case 0: {
                                if (TAShaderManager.shouldUseShaders()) {
                                    TAShaderManager.enableShader(TAShaders.FLUX_RIFT, TAShaders.SHADER_CALLBACK_GENERIC_SPHERE);
                                }
                                else {
                                    GlStateManager.func_179131_c(0.1f, 0.4f, 0.5f, 1.0f);
                                }
                                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.RIFT);
                                break;
                            }
                            case 1: {
                                if (TAShaderManager.shouldUseShaders()) {
                                    TAShaderManager.enableShader(TAShaders.FRACTURE, TAShaders.SHADER_CALLBACK_GENERIC_SPHERE);
                                }
                                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.EMPTINESS_SKY);
                                break;
                            }
                            case 2: {
                                if (TAShaderManager.shouldUseShaders()) {
                                    TAShaderManager.enableShader(TAShaders.MIRROR, TAShaders.SHADER_CALLBACK_GENERIC_SPHERE);
                                }
                                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.MIRROR);
                                break;
                            }
                            default: {
                                Minecraft.func_71410_x().field_71446_o.func_110577_a(TATextures.RIFT);
                                break;
                            }
                        }
                        for (final IShaderRenderingCallback tile : toRender) {
                            tile.renderWithShader(type, rX, rY, rZ);
                        }
                        if (TAShaderManager.shouldUseShaders()) {
                            TAShaderManager.disableShader();
                        }
                        else {
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        }
                        toRender.clear();
                    }
                }
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                GlStateManager.func_179129_p();
                GlStateManager.func_179145_e();
                RenderEventHandler.renderShaders = false;
            }
        }
    }
    
    @SubscribeEvent
    public static void onRenderWorldLast(final RenderWorldLastEvent event) {
        final Entity rv = (Entity)((Minecraft.func_71410_x().func_175606_aa() != null) ? Minecraft.func_71410_x().func_175606_aa() : Minecraft.func_71410_x().field_71439_g);
        final Vec3d eyePos = rv.func_174824_e(event.getPartialTicks());
        final WorldClient world = Minecraft.func_71410_x().field_71441_e;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-(rv.field_70142_S + (rv.field_70165_t - rv.field_70142_S) * event.getPartialTicks()), -(rv.field_70137_T + (rv.field_70163_u - rv.field_70137_T) * event.getPartialTicks()), -(rv.field_70136_U + (rv.field_70161_v - rv.field_70136_U) * event.getPartialTicks()));
        final Collection<IImpetusNode> nodes = ImpetusRenderingManager.getAllRenderableNodes(world.field_73011_w.getDimension());
        if (!nodes.isEmpty()) {
            IImpetusNode node = null;
            final List<IImpetusNode> renderNodes = nodes.stream().filter(node -> {
                if (world.func_175667_e(node.getLocation().getPos())) {
                    final TileEntity tile = world.func_175625_s(node.getLocation().getPos());
                    final boolean b2;
                    if (tile != null && tile.hasCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null)) {
                        if (eyePos.func_72436_e(new Vec3d((Vec3i)node.getLocation().getPos())) < 16384.0) {
                            return b2;
                        }
                    }
                    return b2;
                }
                else {
                    return false;
                }
            }).sorted(Comparator.comparingDouble(node -> eyePos.func_72436_e(new Vec3d((Vec3i)node.getLocation().getPos()))).reversed()).collect((Collector<? super IImpetusNode, ?, List<IImpetusNode>>)Collectors.toList());
            final Iterator<IImpetusNode> iterator2 = renderNodes.iterator();
            while (iterator2.hasNext()) {
                node = iterator2.next();
                for (final IImpetusNode out : ((INode<Graph, IImpetusNode>)node).getOutputs()) {
                    if (node.shouldPhysicalBeamLinkTo(out) && out.shouldPhysicalBeamLinkTo(node)) {
                        renderNormalBeam(rv, event.getPartialTicks(), node.getBeamEndpoint(), out.getBeamEndpoint());
                    }
                }
            }
        }
        final long time = world.func_82737_E();
        final Iterator<Object2LongMap.Entry<DimensionalBlockPos[]>> iterator = (Iterator<Object2LongMap.Entry<DimensionalBlockPos[]>>)RenderEventHandler.TRANSACTIONS.object2LongEntrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<DimensionalBlockPos[], Long> entry = (Map.Entry)iterator.next();
            final DimensionalBlockPos[] array = entry.getKey();
            final long passed = time - entry.getValue();
            if (passed < 0L || passed > 60.0) {
                iterator.remove();
            }
            else {
                for (int i = 0; i < array.length - 1; ++i) {
                    final IImpetusNode start = ImpetusRenderingManager.findNodeByPosition(array[i]);
                    final IImpetusNode end = ImpetusRenderingManager.findNodeByPosition(array[i + 1]);
                    if (start != null && end != null && start.shouldPhysicalBeamLinkTo(end) && end.shouldPhysicalBeamLinkTo(start)) {
                        renderStrongLaser(rv, event.getPartialTicks(), eyePos, start.getBeamEndpoint(), end.getBeamEndpoint(), 1.0 - passed / 60.0);
                    }
                }
            }
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        for (final ItemStack stack : player.func_184214_aD()) {
            final IImpetusLinker linker = (IImpetusLinker)stack.getCapability((Capability)CapabilityImpetusLinker.IMPETUS_LINKER, (EnumFacing)null);
            if (linker != null) {
                final DimensionalBlockPos dimPos = linker.getOrigin();
                if (dimPos.isInvalid() || player.field_71093_bK != dimPos.getDimension()) {
                    continue;
                }
                final BlockPos pos = dimPos.getPos();
                if (!world.func_175667_e(pos) || world.func_175625_s(pos) == null) {
                    continue;
                }
                final IImpetusNode cap = (IImpetusNode)world.func_175625_s(pos).getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (cap == null) {
                    continue;
                }
                final Vec3d eyes = player.func_174824_e(event.getPartialTicks());
                if (pos.func_177954_c(eyes.field_72450_a, eyes.field_72448_b, eyes.field_72449_c) < 4096.0) {
                    renderCubeFrame(rv, event.getPartialTicks(), rv.func_174824_e(event.getPartialTicks()), pos, player.field_70170_p.func_180495_p(pos).func_185900_c((IBlockAccess)player.field_70170_p, pos), 0.8f, 0.8f, 1.0f, 1.0f);
                }
                RenderEventHandler.FRAME_COLORS.clear();
                for (final DimensionalBlockPos p : cap.getInputLocations()) {
                    RenderEventHandler.FRAME_COLORS.addTo((Object)p, 1);
                }
                for (final DimensionalBlockPos p : cap.getOutputLocations()) {
                    RenderEventHandler.FRAME_COLORS.addTo((Object)p, 2);
                }
                for (final DimensionalBlockPos p : RenderEventHandler.FRAME_COLORS.keySet()) {
                    if (p.getDimension() == player.field_71093_bK && p.getPos().func_177954_c(eyes.field_72450_a, eyes.field_72448_b, eyes.field_72449_c) < 4096.0) {
                        final int color = RenderEventHandler.FRAME_COLORS.getInt((Object)p);
                        float r = 0.8f;
                        float g = 0.8f;
                        float b = 0.8f;
                        final float a = 0.8f;
                        switch (color) {
                            case 1: {
                                r = 1.0f;
                                break;
                            }
                            case 2: {
                                g = 1.0f;
                                break;
                            }
                            default: {
                                r = 1.0f;
                                b = 1.0f;
                                break;
                            }
                        }
                        renderCubeFrame(rv, event.getPartialTicks(), rv.func_174824_e(event.getPartialTicks()), p.getPos(), player.field_70170_p.func_180495_p(p.getPos()).func_185900_c((IBlockAccess)player.field_70170_p, p.getPos()), r, g, b, a);
                    }
                }
            }
        }
        final ArrayList<EntityLivingBase> toRemove = new ArrayList<EntityLivingBase>();
        for (final Map.Entry<EntityLivingBase, FXImpulseBeam> entry2 : RenderEventHandler.IMPULSE_CACHE.asMap().entrySet()) {
            if (findImpulseCannon(entry2.getKey()) != null) {
                final Vec3d dest = RaytraceHelper.raytracePosition(entry2.getKey(), TAConfig.cannonBeamRange.getValue(), event.getPartialTicks());
                entry2.getValue().updateBeamTarget(dest.field_72450_a, dest.field_72448_b, dest.field_72449_c);
            }
            else {
                toRemove.add(entry2.getKey());
            }
        }
        for (final EntityLivingBase e : toRemove) {
            RenderEventHandler.IMPULSE_CACHE.invalidate((Object)e);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        CAST_CACHE = CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterWrite(3000L, TimeUnit.MILLISECONDS).maximumSize(250L).build();
        IMPULSE_CACHE = CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterAccess(3000L, TimeUnit.MILLISECONDS).weakKeys().maximumSize(50L).removalListener(k -> ((FXImpulseBeam)k.getValue()).func_187112_i()).build();
        TRANSACTIONS = new Object2LongOpenHashMap();
        FRAME_COLORS = new Object2IntOpenHashMap();
        RenderEventHandler.renderShaders = false;
        SHADER_RENDERS = new ArrayList<ArrayList<IShaderRenderingCallback>>(ShaderType.values().length);
        RenderEventHandler.tempArmor = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < ShaderType.values().length; ++i) {
            RenderEventHandler.SHADER_RENDERS.add(new ArrayList<IShaderRenderingCallback>());
        }
    }
}
