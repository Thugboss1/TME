// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client;

import appeng.entity.RenderTinyTNTPrimed;
import appeng.entity.RenderFloatingItem;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import appeng.client.render.tesr.InscriberTESR;
import appeng.client.render.textures.ParticleTextures;
import net.minecraftforge.client.event.TextureStitchEvent;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.util.EnumHand;
import appeng.helpers.IMouseWheelItem;
import net.minecraftforge.client.event.MouseEvent;
import appeng.client.render.effects.LightningArcFX;
import appeng.client.render.effects.LightningFX;
import appeng.client.render.effects.EnergyFx;
import appeng.client.render.effects.CraftingFx;
import net.minecraft.init.Items;
import appeng.client.render.effects.VibrantFX;
import appeng.core.AppEng;
import net.minecraft.client.particle.Particle;
import appeng.client.render.effects.AssemblerFX;
import appeng.core.sync.packets.PacketAssemblerAnimation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.GlStateManager;
import appeng.hooks.TickHandler;
import net.minecraftforge.client.event.RenderLivingEvent;
import appeng.api.parts.CableRenderMode;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import net.minecraft.util.math.Vec3d;
import appeng.core.AEConfig;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import appeng.block.AEBaseBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.Minecraft;
import appeng.util.Platform;
import net.minecraft.world.World;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import appeng.entity.EntityFloatingItem;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import appeng.entity.EntityTinyTNTPrimed;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import appeng.client.render.model.UVLModelLoader;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.settings.KeyBinding;
import java.util.EnumMap;
import appeng.server.ServerHelper;

public class ClientHelper extends ServerHelper
{
    private static final String KEY_CATEGORY = "key.appliedenergistics2.category";
    private final EnumMap<ActionKey, KeyBinding> bindings;
    
    public ClientHelper() {
        this.bindings = new EnumMap<ActionKey, KeyBinding>(ActionKey.class);
    }
    
    @Override
    public void preinit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        if (!FMLClientHandler.instance().hasOptifine() && ForgeModContainer.forgeLightPipelineEnabled) {
            ModelLoaderRegistry.registerLoader((ICustomModelLoader)UVLModelLoader.INSTANCE);
        }
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityTinyTNTPrimed.class, manager -> new RenderTinyTNTPrimed(manager));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFloatingItem.class, manager -> new RenderFloatingItem(manager));
    }
    
    @Override
    public void init() {
        for (final ActionKey key : ActionKey.values()) {
            final KeyBinding binding = new KeyBinding(key.getTranslationKey(), key.getDefaultKey(), "key.appliedenergistics2.category");
            ClientRegistry.registerKeyBinding(binding);
            this.bindings.put(key, binding);
        }
    }
    
    @Override
    public World getWorld() {
        if (Platform.isClient()) {
            return (World)Minecraft.func_71410_x().field_71441_e;
        }
        return super.getWorld();
    }
    
    @Override
    public void bindTileEntitySpecialRenderer(final Class<? extends TileEntity> tile, final AEBaseBlock blk) {
    }
    
    @Override
    public List<EntityPlayer> getPlayers() {
        if (Platform.isClient()) {
            final List<EntityPlayer> o = new ArrayList<EntityPlayer>();
            o.add((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            return o;
        }
        return super.getPlayers();
    }
    
    @Override
    public void spawnEffect(final EffectType effect, final World world, final double posX, final double posY, final double posZ, final Object o) {
        if (AEConfig.instance().isEnableEffects()) {
            switch (effect) {
                case Assembler: {
                    this.spawnAssembler(world, posX, posY, posZ, o);
                    return;
                }
                case Vibrant: {
                    this.spawnVibrant(world, posX, posY, posZ);
                    return;
                }
                case Crafting: {
                    this.spawnCrafting(world, posX, posY, posZ);
                    return;
                }
                case Energy: {
                    this.spawnEnergy(world, posX, posY, posZ);
                    return;
                }
                case Lightning: {
                    this.spawnLightning(world, posX, posY, posZ);
                    return;
                }
                case LightningArc: {
                    this.spawnLightningArc(world, posX, posY, posZ, (Vec3d)o);
                }
            }
        }
    }
    
    @Override
    public boolean shouldAddParticles(final Random r) {
        final int setting = Minecraft.func_71410_x().field_71474_y.field_74362_aa;
        return setting != 2 && (setting == 0 || r.nextInt(2 * (setting + 1)) == 0);
    }
    
    @Override
    public RayTraceResult getRTR() {
        return Minecraft.func_71410_x().field_71476_x;
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public CableRenderMode getRenderMode() {
        if (Platform.isServer()) {
            return super.getRenderMode();
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        return this.renderModeForPlayer(player);
    }
    
    @Override
    public void triggerUpdates() {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null || mc.field_71441_e == null) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        final int x = (int)player.field_70165_t;
        final int y = (int)player.field_70163_u;
        final int z = (int)player.field_70161_v;
        final int range = 256;
        mc.field_71441_e.func_147458_c(x - 256, y - 256, z - 256, x + 256, y + 256, z + 256);
    }
    
    @SubscribeEvent
    public void postPlayerRender(final RenderLivingEvent.Pre p) {
        final TickHandler.PlayerColor player = TickHandler.INSTANCE.getPlayerColors().get(p.getEntity().func_145782_y());
        if (player != null) {
            final AEColor col = player.myColor;
            final float r = (float)(0xFF & col.mediumVariant >> 16);
            final float g = (float)(0xFF & col.mediumVariant >> 8);
            final float b = (float)(0xFF & col.mediumVariant);
            GlStateManager.func_179124_c(r / 255.0f, g / 255.0f, b / 255.0f);
        }
    }
    
    private void spawnAssembler(final World world, final double posX, final double posY, final double posZ, final Object o) {
        final PacketAssemblerAnimation paa = (PacketAssemblerAnimation)o;
        final AssemblerFX fx = new AssemblerFX(world, posX, posY, posZ, 0.0, 0.0, 0.0, paa.rate, paa.is);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
    }
    
    private void spawnVibrant(final World w, final double x, final double y, final double z) {
        if (AppEng.proxy.shouldAddParticles(Platform.getRandom())) {
            final double d0 = (Platform.getRandomFloat() - 0.5f) * 0.26;
            final double d2 = (Platform.getRandomFloat() - 0.5f) * 0.26;
            final double d3 = (Platform.getRandomFloat() - 0.5f) * 0.26;
            final VibrantFX fx = new VibrantFX(w, x + d0, y + d2, z + d3, 0.0, 0.0, 0.0);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
        }
    }
    
    private void spawnCrafting(final World w, final double posX, final double posY, final double posZ) {
        final float x = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final float y = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final float z = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final CraftingFx fx = new CraftingFx(w, posX + x, posY + y, posZ + z, Items.field_151045_i);
        fx.setMotionX(-x * 0.2f);
        fx.setMotionY(-y * 0.2f);
        fx.setMotionZ(-z * 0.2f);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
    }
    
    private void spawnEnergy(final World w, final double posX, final double posY, final double posZ) {
        final float x = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final float y = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final float z = (float)(Platform.getRandomInt() % 100 * 0.01 - 0.5) * 0.7f;
        final EnergyFx fx = new EnergyFx(w, posX + x, posY + y, posZ + z, Items.field_151045_i);
        fx.setMotionX(-x * 0.1f);
        fx.setMotionY(-y * 0.1f);
        fx.setMotionZ(-z * 0.1f);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
    }
    
    private void spawnLightning(final World world, final double posX, final double posY, final double posZ) {
        final LightningFX fx = new LightningFX(world, posX, posY + 0.30000001192092896, posZ, 0.0, 0.0, 0.0);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
    }
    
    private void spawnLightningArc(final World world, final double posX, final double posY, final double posZ, final Vec3d second) {
        final LightningFX fx = new LightningArcFX(world, posX, posY, posZ, second.field_72450_a, second.field_72448_b, second.field_72449_c, 0.0, 0.0, 0.0);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
    }
    
    @SubscribeEvent
    public void wheelEvent(final MouseEvent me) {
        if (me.getDwheel() == 0) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        if (player.func_70093_af()) {
            final boolean mainHand = player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof IMouseWheelItem;
            final boolean offHand = player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() instanceof IMouseWheelItem;
            if (!mainHand) {
                if (!offHand) {
                    return;
                }
            }
            try {
                NetworkHandler.instance().sendToServer(new PacketValueConfig("Item", (me.getDwheel() > 0) ? "WheelUp" : "WheelDown"));
                me.setCanceled(true);
            }
            catch (final IOException e) {
                AELog.debug(e);
            }
        }
    }
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent.Pre event) {
        ParticleTextures.registerSprite(event);
        InscriberTESR.registerTexture(event);
    }
    
    @Override
    public boolean isKeyPressed(final ActionKey key) {
        return this.bindings.get(key).func_151468_f();
    }
    
    @Override
    public boolean isActionKey(final ActionKey key, final int pressedKeyCode) {
        return this.bindings.get(key).isActiveAndMatches(pressedKeyCode);
    }
}
