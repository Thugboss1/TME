// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.events;

import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.lib.utils.Utils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.thaumicadditions.client.HudHandlerHookTAR;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.client.event.RenderPlayerEvent;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.thaumicadditions.items.tools.ItemVoidThaumometer;
import com.zeitheron.hammercore.client.render.shader.ShaderProgram;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.ARBShaderObjects;
import com.zeitheron.hammercore.client.render.shader.impl.ShaderEnderField;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemArmor;
import net.minecraft.client.resources.I18n;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import com.zeitheron.thaumicadditions.utils.Foods;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import com.zeitheron.thaumicadditions.api.AttributesTAR;
import net.minecraft.client.audio.PositionedSound;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.lang.reflect.Field;
import net.minecraft.profiler.Profiler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import java.util.ConcurrentModificationException;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import com.zeitheron.thaumicadditions.client.ParticleHooksTAR;
import thaumcraft.client.fx.particles.FXGeneric;
import thaumcraft.client.fx.ParticleEngine;
import com.zeitheron.thaumicadditions.items.armor.ItemMithminiteDress;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Map;
import com.zeitheron.hammercore.client.render.world.VirtualWorld;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import java.lang.ref.WeakReference;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.particle.Particle;
import java.util.List;

public class ClientEventReactor
{
    public static final ClientEventReactor REACTOR;
    final List<Particle> sounding;
    final List<BlockPos> excludesRAJ;
    boolean voidThaumometer;
    WeakReference<TileSeal> seal_MH;
    int sealHoverTime_MH;
    final VirtualWorld ores;
    private Map<EntityEquipmentSlot, ItemStack> armor;
    
    public ClientEventReactor() {
        this.sounding = new ArrayList<Particle>();
        this.excludesRAJ = new ArrayList<BlockPos>();
        this.ores = new VirtualWorld();
        this.armor = new HashMap<EntityEquipmentSlot, ItemStack>();
    }
    
    public static void translatePlayerIrrelative(final double x, final double y, final double z) {
        GlStateManager.func_179137_b(x - TileEntityRendererDispatcher.field_147554_b, y - TileEntityRendererDispatcher.field_147555_c, z - TileEntityRendererDispatcher.field_147552_d);
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent cte) {
        if (cte.phase == TickEvent.Phase.START) {
            return;
        }
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        boolean mithminiteHelm = false;
        final ItemStack head;
        if (world != null && player != null && !(head = player.func_184582_a(EntityEquipmentSlot.HEAD)).func_190926_b() && head.func_77973_b() instanceof ItemMithminiteDress) {
            mithminiteHelm = true;
            final Profiler prof = Minecraft.func_71410_x().field_71424_I;
            prof.func_76320_a("sounding_figure_ores");
            final Field particles = ParticleEngine.class.getDeclaredFields()[2];
            particles.setAccessible(true);
            try {
                final HashMap<Integer, ArrayList<Particle>>[] ps = (HashMap<Integer, ArrayList<Particle>>[])particles.get(null);
                final int pss = this.sounding.size();
                this.sounding.clear();
                for (final HashMap<Integer, ArrayList<Particle>> effects : ps) {
                    final ArrayList<Particle> listParticles = effects.get(world.field_73011_w.getDimension());
                    if (listParticles != null) {
                        for (final Particle fx : listParticles) {
                            if (fx instanceof FXGeneric) {
                                final FXGeneric fxg = (FXGeneric)fx;
                                if (!ParticleHooksTAR.isSoundingFX(fxg)) {
                                    continue;
                                }
                                this.sounding.add((Particle)fxg);
                            }
                        }
                    }
                }
                if (pss != this.sounding.size()) {
                    this.excludesRAJ.clear();
                    prof.func_76320_a("render");
                    for (int i = 0; i < this.sounding.size(); ++i) {
                        final Particle s = this.sounding.get(i);
                        this.renderAllAdjacent(world, new BlockPos(s.field_187126_f, s.field_187127_g, s.field_187128_h), null, null);
                    }
                    prof.func_76318_c("sort");
                    this.excludesRAJ.sort((a, b) -> {
                        final double da = a.func_177954_c(TileEntityRendererDispatcher.field_147554_b, TileEntityRendererDispatcher.field_147555_c, TileEntityRendererDispatcher.field_147552_d) * 100.0;
                        final double db = b.func_177954_c(TileEntityRendererDispatcher.field_147554_b, TileEntityRendererDispatcher.field_147555_c, TileEntityRendererDispatcher.field_147552_d) * 100.0;
                        return (int)(db - da);
                    });
                    prof.func_76319_b();
                }
            }
            catch (final IllegalArgumentException | IllegalAccessException | ConcurrentModificationException ex) {}
            prof.func_76319_b();
        }
        else {
            this.sounding.clear();
            this.excludesRAJ.clear();
        }
        final RayTraceResult over;
        if (mithminiteHelm && (over = Minecraft.func_71410_x().field_71476_x) != null && over.field_72313_a == RayTraceResult.Type.BLOCK && world.func_175625_s(over.func_178782_a()) instanceof TileSeal) {
            if (this.sealHoverTime_MH < 20) {
                ++this.sealHoverTime_MH;
            }
            else {
                this.seal_MH = new WeakReference<TileSeal>((TileSeal)world.func_175625_s(over.func_178782_a()));
            }
        }
        else {
            this.seal_MH = null;
            this.sealHoverTime_MH = 0;
        }
    }
    
    @SubscribeEvent
    public void soundEvent(final PlaySoundEvent e) {
        if (e.getSound() instanceof PositionedSound) {
            final PositionedSound ps = (PositionedSound)e.getSound();
            final Field volume = PositionedSound.class.getDeclaredFields()[4];
            volume.setAccessible(true);
            if (volume.getType() == Float.TYPE) {
                try {
                    float f = volume.getFloat(ps);
                    if (Minecraft.func_71410_x().field_71439_g != null) {
                        final IAttributeInstance ss = Minecraft.func_71410_x().field_71439_g.func_110148_a(AttributesTAR.SOUND_SENSIVITY);
                        f *= (float)ss.func_111126_e();
                    }
                    volume.setFloat(ps, f);
                }
                catch (final Throwable err) {
                    err.printStackTrace();
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void tooltipEvent(final ItemTooltipEvent e) {
        final ItemStack stack = e.getItemStack();
        final AspectList salt;
        if (!stack.func_190926_b() && Foods.isFood(stack.func_77973_b()) && (salt = EdibleAspect.getSalt(stack)).visSize() > 0) {
            e.getToolTip().add(I18n.func_135052_a("tooltip.thaumadditions:vis", new Object[] { salt.visSize(), 32 }));
            for (final Aspect a : salt.getAspectsSortedByName()) {
                e.getToolTip().add(a.getName() + " x" + salt.getAmount(a));
            }
        }
        if (stack.func_77973_b() instanceof ItemArmor && stack.func_77942_o() && stack.func_77978_p().func_74767_n("TAR_PHANTOM")) {
            e.getToolTip().add(TextFormatting.DARK_AQUA + I18n.func_135052_a("tooltip.thaumadditions:phantom", new Object[0]));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void renderWorldLast(final RenderWorldLastEvent e) {
        EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        final Profiler prof = Minecraft.func_71410_x().field_71424_I;
        prof.func_76320_a("sounding_render_ores");
        final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
        final BufferBuilder bb = Tessellator.func_178181_a().func_178180_c();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final BlockPos origin = this.excludesRAJ.isEmpty() ? BlockPos.field_177992_a : this.excludesRAJ.get(0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        translatePlayerIrrelative(0.0, 0.0, 0.0);
        UtilsFX.bindTexture("minecraft", "textures/entity/end_portal.png");
        if (ShaderEnderField.endShader == null) {
            ShaderEnderField.reloadShader();
        }
        ShaderEnderField.endShader.freeBindShader();
        ARBShaderObjects.glUniform4fARB(ShaderEnderField.endShader.getUniformLoc("color"), 0.044f, 0.036f, 0.063f, 0.2f);
        GlStateManager.func_179097_i();
        bb.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        for (int c = this.excludesRAJ.size(), i = 0; i < c; ++i) {
            final BlockPos pos = this.excludesRAJ.get(i);
            IBlockState state = world.func_180495_p(pos).func_185899_b((IBlockAccess)world, pos);
            final IBakedModel model = brd.func_184389_a(state);
            state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
            brd.func_175019_b().func_178267_a((IBlockAccess)this.ores, model, state, pos, bb, true);
        }
        Tessellator.func_178181_a().func_78381_a();
        ShaderProgram.unbindShader();
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
        prof.func_76319_b();
        if (this.voidThaumometer) {
            final EntityFluxRift rift = ItemVoidThaumometer.getSelectedRift();
            if (rift != null) {
                double x = 0.0;
                double y = 0.0;
                double z = 0.0;
                for (final Vec3d p : rift.points) {
                    x += p.field_72450_a;
                    y += p.field_72448_b;
                    z += p.field_72449_c;
                }
                final int np = rift.points.size();
                x /= np;
                y /= np;
                z /= np;
                x += rift.field_70165_t;
                y += rift.field_70163_u + 1.0;
                z += rift.field_70161_v;
                if (Minecraft.func_71410_x().func_175606_aa() instanceof EntityPlayer) {
                    final String text = I18n.func_135052_a("stability." + rift.getStability(), new Object[0]) + (rift.getCollapse() ? ", Collapsing..." : "");
                    final float scale = 1.5f;
                    final float partialTicks = e.getPartialTicks();
                    player = (EntityPlayer)Minecraft.func_71410_x().func_175606_aa();
                    final double iPX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
                    final double iPY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
                    final double iPZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
                    GL11.glPushMatrix();
                    GL11.glTranslated(-iPX + x + 0.5, -iPY + y + 0.5, -iPZ + z + 0.5);
                    final float xd = (float)(iPX - (x + 0.5));
                    final float zd = (float)(iPZ - (z + 0.5));
                    final float rotYaw = (float)(Math.atan2(xd, zd) * 180.0 / 3.141592653589793);
                    GL11.glRotatef(rotYaw + 180.0f, 0.0f, 1.0f, 0.0f);
                    GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
                    GL11.glScalef(0.02f * scale, 0.02f * scale, 0.02f * scale);
                    final int sw = Minecraft.func_71410_x().field_71466_p.func_78256_a(text);
                    GL11.glEnable(3042);
                    GL11.glBlendFunc(770, 771);
                    Minecraft.func_71410_x().field_71466_p.func_78276_b(text, 1 - sw / 2, 1, 1118481);
                    GL11.glTranslated(0.0, 0.0, -0.1);
                    Minecraft.func_71410_x().field_71466_p.func_78276_b(text, -sw / 2, 0, 16777215);
                    GL11.glPopMatrix();
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void preRenderPlayer(final RenderPlayerEvent.Pre e) {
        final EntityPlayer player = e.getEntityPlayer();
        for (final EntityEquipmentSlot s : EntityEquipmentSlot.values()) {
            if (s.func_188452_c() != 0 && s.func_188452_c() != 5) {
                final ItemStack stack = player.func_184582_a(s);
                if (!stack.func_190926_b() && stack.func_77942_o() && stack.func_77978_p().func_74767_n("TAR_PHANTOM")) {
                    player.field_71071_by.field_70460_b.set(s.func_188454_b(), (Object)ItemStack.field_190927_a);
                    this.armor.put(s, stack);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void postRenderPlayer(final RenderPlayerEvent.Post e) {
        final EntityPlayer player = e.getEntityPlayer();
        for (final EntityEquipmentSlot s : EntityEquipmentSlot.values()) {
            if (s.func_188452_c() != 0 && s.func_188452_c() != 5 && this.armor.containsKey(s)) {
                player.field_71071_by.field_70460_b.set(s.func_188454_b(), (Object)this.armor.remove(s));
            }
        }
    }
    
    @SubscribeEvent
    public void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final Minecraft mc = FMLClientHandler.instance().getClient();
            if (Minecraft.func_71410_x().func_175606_aa() instanceof EntityPlayer) {
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().func_175606_aa();
                final long time = System.currentTimeMillis();
                if (player != null) {
                    this.renderHuds(mc, event.renderTickTime, player, time);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    void renderHuds(final Minecraft mc, final float renderTickTime, final EntityPlayer player, final long time) {
        GL11.glPushMatrix();
        final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, sr.func_78327_c(), sr.func_78324_d(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
        final int ww = sr.func_78326_a();
        final int hh = sr.func_78328_b();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        if (mc.field_71415_G && Minecraft.func_71382_s()) {
            UtilsFX.bindTexture("thaumcraft", "textures/gui/hud.png");
            ItemStack handStack = player.func_184614_ca();
            boolean rT = false;
            for (int a = 0; a < 2; ++a) {
                if (handStack != null && !handStack.func_190926_b() && !rT && handStack.func_77973_b() instanceof ItemVoidThaumometer) {
                    HudHandlerHookTAR.renderThaumometer(mc, renderTickTime, player, time, ww, hh, 0);
                    rT = true;
                }
                handStack = player.func_184592_cb();
            }
            this.voidThaumometer = rT;
            final TileSeal seal;
            if (this.seal_MH != null && (seal = this.seal_MH.get()) != null) {
                final int xSize = 192;
                final int ySize = 96;
                final int guiLeft = (sr.func_78326_a() - xSize) / 2;
                final int guiTop = (sr.func_78328_b() - ySize) / 2;
                final float size = 32.0f;
                final int total = 3;
                final double gap = xSize / total;
                for (int i = 0; i < total; ++i) {
                    final Aspect s = seal.getSymbol(i);
                    UtilsFX.bindTexture("thaumadditions", "textures/gui/widgets.png");
                    GlStateManager.func_179094_E();
                    final float x = (float)(guiLeft + (xSize - size) / 2.0f + gap * (i - 1));
                    final float y = (float)guiTop;
                    GlStateManager.func_179109_b(x, y, 0.0f);
                    GlStateManager.func_179152_a(size / 16.0f, size / 16.0f, size / 16.0f);
                    RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
                    if (s == null) {
                        RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 32.0, 16.0, 16.0);
                    }
                    else {
                        final ItemStack is = ItemSealSymbol.createItem(s, 1);
                        mc.func_175599_af().func_180450_b(is, 0, 0);
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179137_b(9.5, 9.5, 350.0);
                        GlStateManager.func_179139_a(0.3333333333333333, 0.3333333333333333, 0.3333333333333333);
                        thaumcraft.client.lib.UtilsFX.drawTag(0, 0, s, 0.0f, 0, 0.0, 771, 1.0f, false);
                        GlStateManager.func_179121_F();
                    }
                    GlStateManager.func_179121_F();
                }
                String text;
                if (seal.combination == null) {
                    text = I18n.func_135052_a("seal.thaumadditions:none", new Object[0]);
                }
                else {
                    final String d = seal.combination.getDescription(seal);
                    if (d != null) {
                        text = d;
                    }
                    else {
                        text = I18n.func_135052_a("seal.thaumadditions:unconfigured", new Object[] { seal.combination.getModName(), seal.combination.getAuthor() });
                    }
                }
                final FontRenderer fontRenderer = mc.field_71466_p;
                final int width = Math.min(fontRenderer.func_78256_a(text), sr.func_78326_a() / 2);
                fontRenderer.func_78279_b(text, (sr.func_78326_a() - width) / 2 + 1, guiTop + 37 + (ySize - 36) / 2, width, -12303292);
                fontRenderer.func_78279_b(text, (sr.func_78326_a() - width) / 2, guiTop + 36 + (ySize - 36) / 2, width, -1);
            }
        }
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }
    
    private void renderAllAdjacent(final World world, final BlockPos pos, final BufferBuilder bb, final BlockRendererDispatcher brd) {
        if (this.excludesRAJ.size() >= 8192 || this.excludesRAJ.contains(pos) || !Utils.isOreBlock(world, pos)) {
            return;
        }
        this.excludesRAJ.add(pos);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        this.ores.setBlockState(pos, state);
        this.ores.setTileEntity(pos, world.func_175625_s(pos));
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos rem = pos.func_177972_a(face);
            if (block == world.func_180495_p(rem).func_177230_c() && !this.excludesRAJ.contains(rem)) {
                this.renderAllAdjacent(world, rem, bb, brd);
            }
        }
    }
    
    @SubscribeEvent
    public void fixFOV(final FOVUpdateEvent e) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null && player.getEntityData().func_74762_e("TAR_LockFOV") > 0) {
            e.setNewfov(1.0f);
        }
    }
    
    static {
        REACTOR = new ClientEventReactor();
    }
}
