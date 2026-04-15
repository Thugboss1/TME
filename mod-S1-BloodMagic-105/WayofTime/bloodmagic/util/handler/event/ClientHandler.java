// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import WayofTime.bloodmagic.util.Constants;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.SigilHoldingPacketProcessor;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.client.render.block.RenderFakeBlocks;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.RitualComponent;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.GlStateManager;
import java.util.HashSet;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.google.common.collect.SetMultimap;
import java.util.Iterator;
import java.util.List;
import WayofTime.bloodmagic.util.BMLog;
import java.util.Collection;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.ArrayList;
import java.util.Set;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.client.model.ModelLoader;
import java.util.Map;
import com.google.common.base.Stopwatch;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraftforge.client.event.ModelBakeEvent;
import WayofTime.bloodmagic.client.key.KeyBindings;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.client.entity.EntityPlayerSP;
import WayofTime.bloodmagic.item.ItemRitualDiviner;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.audio.ISound;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.util.GhostItemHelper;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic", value = { Side.CLIENT })
@SideOnly(Side.CLIENT)
public class ClientHandler
{
    public static final boolean SUPPRESS_ASSET_ERRORS = true;
    public static TextureAtlasSprite ritualStoneBlank;
    public static TextureAtlasSprite ritualStoneWater;
    public static TextureAtlasSprite ritualStoneFire;
    public static TextureAtlasSprite ritualStoneEarth;
    public static TextureAtlasSprite ritualStoneAir;
    public static TextureAtlasSprite ritualStoneDawn;
    public static TextureAtlasSprite ritualStoneDusk;
    public static TextureAtlasSprite blankBloodRune;
    public static TextureAtlasSprite stoneBrick;
    public static TextureAtlasSprite glowstone;
    public static TextureAtlasSprite bloodStoneBrick;
    public static TextureAtlasSprite beacon;
    public static TextureAtlasSprite crystalCluster;
    public static Minecraft minecraft;
    private static TileMasterRitualStone mrsHoloTile;
    private static Ritual mrsHoloRitual;
    private static EnumFacing mrsHoloDirection;
    private static boolean mrsHoloDisplay;
    
    @SubscribeEvent
    public static void onTooltipEvent(final ItemTooltipEvent event) {
        final ItemStack stack = event.getItemStack();
        if (stack.func_190926_b()) {
            return;
        }
        if (GhostItemHelper.hasGhostAmount(stack)) {
            final int amount = GhostItemHelper.getItemGhostAmount(stack);
            if (amount == 0) {
                event.getToolTip().add(TextHelper.localize("tooltip.bloodmagic.ghost.everything", new Object[0]));
            }
            else {
                event.getToolTip().add(TextHelper.localize("tooltip.bloodmagic.ghost.amount", amount));
            }
        }
    }
    
    @SubscribeEvent
    public static void onSoundEvent(final PlaySoundEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null && player.func_70644_a(RegistrarBloodMagic.DEAFNESS)) {
            event.setResultSound((ISound)null);
        }
    }
    
    @SubscribeEvent
    public static void onTextureStitch(final TextureStitchEvent.Pre event) {
        final String BLOCKS = "blocks";
        ClientHandler.ritualStoneBlank = forName(event.getMap(), "RitualStone", "blocks");
        ClientHandler.ritualStoneWater = forName(event.getMap(), "WaterRitualStone", "blocks");
        ClientHandler.ritualStoneFire = forName(event.getMap(), "FireRitualStone", "blocks");
        ClientHandler.ritualStoneEarth = forName(event.getMap(), "EarthRitualStone", "blocks");
        ClientHandler.ritualStoneAir = forName(event.getMap(), "AirRitualStone", "blocks");
        ClientHandler.ritualStoneDawn = forName(event.getMap(), "LightRitualStone", "blocks");
        ClientHandler.ritualStoneDusk = forName(event.getMap(), "DuskRitualStone", "blocks");
        ClientHandler.blankBloodRune = forName(event.getMap(), "BlankRune", "blocks");
        ClientHandler.stoneBrick = event.getMap().func_174942_a(new ResourceLocation("minecraft:blocks/stonebrick"));
        ClientHandler.glowstone = event.getMap().func_174942_a(new ResourceLocation("minecraft:blocks/glowstone"));
        ClientHandler.bloodStoneBrick = forName(event.getMap(), "BloodStoneBrick", "blocks");
        ClientHandler.beacon = event.getMap().func_174942_a(new ResourceLocation("minecraft:blocks/beacon"));
        ClientHandler.crystalCluster = forName(event.getMap(), "ShardCluster", "blocks");
    }
    
    @SubscribeEvent
    public static void render(final RenderWorldLastEvent event) {
        final EntityPlayerSP player = ClientHandler.minecraft.field_71439_g;
        final World world = player.func_130014_f_();
        if (ClientHandler.mrsHoloTile != null) {
            if (world.func_175625_s(ClientHandler.mrsHoloTile.func_174877_v()) instanceof TileMasterRitualStone) {
                if (ClientHandler.mrsHoloDisplay) {
                    renderRitualStones(ClientHandler.mrsHoloTile, event.getPartialTicks());
                }
                else {
                    setRitualHoloToNull();
                }
            }
            else {
                setRitualHoloToNull();
            }
        }
        if (ClientHandler.minecraft.field_71476_x == null || ClientHandler.minecraft.field_71476_x.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        final TileEntity tileEntity = world.func_175625_s(ClientHandler.minecraft.field_71476_x.func_178782_a());
        if (tileEntity instanceof TileMasterRitualStone && !player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() instanceof ItemRitualDiviner) {
            renderRitualStones(player, event.getPartialTicks());
        }
    }
    
    @SubscribeEvent
    public static void onMouseEvent(final MouseEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (event.getDwheel() != 0 && player != null && player.func_70093_af()) {
            final ItemStack stack = player.func_184614_ca();
            if (!stack.func_190926_b()) {
                final Item item = stack.func_77973_b();
                if (item instanceof ItemSigilHolding) {
                    cycleSigil(stack, (EntityPlayer)player, event.getDwheel());
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onKey(final InputEvent event) {
        if (!ClientHandler.minecraft.field_71415_G) {
            return;
        }
        for (final KeyBindings keyBinding : KeyBindings.values()) {
            if (keyBinding.getKey().func_151468_f()) {
                keyBinding.handleKeybind();
            }
        }
    }
    
    @SubscribeEvent
    public static void onModelBake(final ModelBakeEvent event) {
        if (BloodMagic.IS_DEV) {
            return;
        }
        final Stopwatch stopwatch = Stopwatch.createStarted();
        final Map<ResourceLocation, Exception> modelErrors = (Map<ResourceLocation, Exception>)ReflectionHelper.getPrivateValue((Class)ModelLoader.class, (Object)event.getModelLoader(), new String[] { "loadingExceptions" });
        final Set<ModelResourceLocation> missingVariants = (Set<ModelResourceLocation>)ReflectionHelper.getPrivateValue((Class)ModelLoader.class, (Object)event.getModelLoader(), new String[] { "missingVariants" });
        final List<ResourceLocation> errored = new ArrayList<ResourceLocation>();
        for (final ResourceLocation modelError : modelErrors.keySet()) {
            if (modelError.func_110624_b().equalsIgnoreCase("bloodmagic")) {
                errored.add(modelError);
            }
        }
        final List<ModelResourceLocation> missing = new ArrayList<ModelResourceLocation>();
        for (final ModelResourceLocation missingVariant : missingVariants) {
            if (missingVariant.func_110624_b().equalsIgnoreCase("bloodmagic")) {
                missing.add(missingVariant);
            }
        }
        for (final ResourceLocation modelError2 : errored) {
            modelErrors.remove(modelError2);
        }
        missingVariants.removeAll(missing);
        if (errored.size() > 0) {
            BMLog.DEBUG.info("Suppressed {} model errors from Blood Magic.", errored.size());
        }
        if (missing.size() > 0) {
            BMLog.DEBUG.info("Suppressed {} variant errors from Blood Magic.", missing.size());
        }
        BMLog.DEBUG.info("Suppressed discovered model/variant errors in {}", stopwatch.stop());
    }
    
    @SubscribeEvent
    public static void onTextureStitch(final TextureStitchEvent.Post event) {
        if (BloodMagic.IS_DEV) {
            return;
        }
        final Stopwatch stopwatch = Stopwatch.createStarted();
        final SetMultimap<String, ResourceLocation> missingTextures = (SetMultimap<String, ResourceLocation>)ReflectionHelper.getPrivateValue((Class)FMLClientHandler.class, (Object)FMLClientHandler.instance(), new String[] { "missingTextures" });
        final Set<String> badTextureDomains = (Set<String>)ReflectionHelper.getPrivateValue((Class)FMLClientHandler.class, (Object)FMLClientHandler.instance(), new String[] { "badTextureDomains" });
        final String mc = "minecraft";
        final String format = "textures/%s.png";
        final Set<ResourceLocation> toRemove = new HashSet<ResourceLocation>();
        if (missingTextures.containsKey((Object)mc)) {
            final Set<ResourceLocation> missingMCTextures = missingTextures.get((Object)mc);
            for (final ResourceLocation texture : missingMCTextures) {
                if (texture.func_110623_a().equalsIgnoreCase(String.format(format, "node")) || texture.func_110623_a().equalsIgnoreCase(String.format(format, "crystal"))) {
                    toRemove.add(texture);
                }
            }
        }
        missingTextures.get((Object)mc).removeAll(toRemove);
        if (missingTextures.get((Object)mc).isEmpty()) {
            missingTextures.keySet().remove(mc);
            badTextureDomains.remove(mc);
        }
        BMLog.DEBUG.info("Suppressed required texture errors in {}", stopwatch.stop());
    }
    
    private static void renderRitualStones(final EntityPlayerSP player, final float partialTicks) {
        final World world = player.func_130014_f_();
        final ItemRitualDiviner ritualDiviner = (ItemRitualDiviner)player.field_71071_by.func_70448_g().func_77973_b();
        final EnumFacing direction = ritualDiviner.getDirection(player.field_71071_by.func_70448_g());
        final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(ritualDiviner.getCurrentRitual(player.field_71071_by.func_70448_g()));
        if (ritual == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.6125f);
        final BlockPos vec3 = ClientHandler.minecraft.field_71476_x.func_178782_a();
        final double posX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double posY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double posZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        for (final RitualComponent ritualComponent : components) {
            final BlockPos vX = vec3.func_177971_a((Vec3i)ritualComponent.getOffset(direction));
            final double minX = vX.func_177958_n() - posX;
            final double minY = vX.func_177956_o() - posY;
            final double minZ = vX.func_177952_p() - posZ;
            if (!world.func_180495_p(vX).func_185914_p()) {
                TextureAtlasSprite texture = null;
                switch (ritualComponent.getRuneType()) {
                    case BLANK: {
                        texture = ClientHandler.ritualStoneBlank;
                        break;
                    }
                    case WATER: {
                        texture = ClientHandler.ritualStoneWater;
                        break;
                    }
                    case FIRE: {
                        texture = ClientHandler.ritualStoneFire;
                        break;
                    }
                    case EARTH: {
                        texture = ClientHandler.ritualStoneEarth;
                        break;
                    }
                    case AIR: {
                        texture = ClientHandler.ritualStoneAir;
                        break;
                    }
                    case DAWN: {
                        texture = ClientHandler.ritualStoneDawn;
                        break;
                    }
                    case DUSK: {
                        texture = ClientHandler.ritualStoneDusk;
                        break;
                    }
                }
                RenderFakeBlocks.drawFakeBlock(texture, minX, minY, minZ);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static void cycleSigil(final ItemStack stack, final EntityPlayer player, final int dWheel) {
        int mode = dWheel;
        if (!ConfigHandler.client.sigilHoldingSkipsEmptySlots) {
            mode = ItemSigilHolding.getCurrentItemOrdinal(stack);
            mode = ((dWheel < 0) ? ItemSigilHolding.next(mode) : ItemSigilHolding.prev(mode));
        }
        ItemSigilHolding.cycleToNextSigil(stack, mode);
        BloodMagicPacketHandler.INSTANCE.sendToServer((IMessage)new SigilHoldingPacketProcessor(player.field_71071_by.field_70461_c, mode));
        final ItemStack newStack = ItemSigilHolding.getItemStackInSlot(stack, ItemSigilHolding.getCurrentItemOrdinal(stack));
        player.func_146105_b((ITextComponent)(newStack.func_190926_b() ? new TextComponentString("") : newStack.func_151000_E()), true);
    }
    
    private static TextureAtlasSprite forName(final TextureMap textureMap, final String name, final String dir) {
        return textureMap.func_174942_a(new ResourceLocation(Constants.Mod.DOMAIN + dir + "/" + name));
    }
    
    public static void renderRitualStones(final TileMasterRitualStone masterRitualStone, final float partialTicks) {
        final EntityPlayerSP player = ClientHandler.minecraft.field_71439_g;
        final World world = player.func_130014_f_();
        final EnumFacing direction = ClientHandler.mrsHoloDirection;
        final Ritual ritual = ClientHandler.mrsHoloRitual;
        if (ritual == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        final BlockPos vec3 = masterRitualStone.func_174877_v();
        final double posX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double posY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double posZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        for (final RitualComponent ritualComponent : components) {
            final BlockPos vX = vec3.func_177971_a((Vec3i)ritualComponent.getOffset(direction));
            final double minX = vX.func_177958_n() - posX;
            final double minY = vX.func_177956_o() - posY;
            final double minZ = vX.func_177952_p() - posZ;
            if (!world.func_180495_p(vX).func_185914_p()) {
                TextureAtlasSprite texture = null;
                switch (ritualComponent.getRuneType()) {
                    case BLANK: {
                        texture = ClientHandler.ritualStoneBlank;
                        break;
                    }
                    case WATER: {
                        texture = ClientHandler.ritualStoneWater;
                        break;
                    }
                    case FIRE: {
                        texture = ClientHandler.ritualStoneFire;
                        break;
                    }
                    case EARTH: {
                        texture = ClientHandler.ritualStoneEarth;
                        break;
                    }
                    case AIR: {
                        texture = ClientHandler.ritualStoneAir;
                        break;
                    }
                    case DAWN: {
                        texture = ClientHandler.ritualStoneDawn;
                        break;
                    }
                    case DUSK: {
                        texture = ClientHandler.ritualStoneDusk;
                        break;
                    }
                }
                RenderFakeBlocks.drawFakeBlock(texture, minX, minY, minZ);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static void setRitualHolo(final TileMasterRitualStone masterRitualStone, final Ritual ritual, final EnumFacing direction, final boolean displayed) {
        ClientHandler.mrsHoloDisplay = displayed;
        ClientHandler.mrsHoloTile = masterRitualStone;
        ClientHandler.mrsHoloRitual = ritual;
        ClientHandler.mrsHoloDirection = direction;
    }
    
    public static void setRitualHoloToNull() {
        ClientHandler.mrsHoloDisplay = false;
        ClientHandler.mrsHoloTile = null;
        ClientHandler.mrsHoloRitual = null;
        ClientHandler.mrsHoloDirection = EnumFacing.NORTH;
    }
    
    static {
        ClientHandler.minecraft = Minecraft.func_71410_x();
    }
}
