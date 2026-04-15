// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.model.ModelBiped;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import org.lwjgl.opengl.GL11;
import blusunrize.immersiveengineering.client.fx.ParticleFractal;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import blusunrize.immersiveengineering.api.Lib;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.World;
import java.util.Collection;
import blusunrize.immersiveengineering.api.tool.IDrillHead;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityTurntable;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import org.lwjgl.input.Mouse;
import blusunrize.immersiveengineering.client.gui.GuiToolbox;
import net.minecraftforge.client.event.GuiScreenEvent;
import blusunrize.immersiveengineering.common.util.network.MessageRevolverRotate;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraft.potion.PotionEffect;
import org.lwjgl.opengl.GLContext;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.RayTraceResult;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.network.MessageRequestBlockUpdate;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxReceiver;
import net.minecraftforge.fluids.FluidUtil;
import blusunrize.immersiveengineering.common.items.ItemDrill;
import blusunrize.immersiveengineering.common.items.ItemRailgun;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.EnumHandSide;
import blusunrize.immersiveengineering.common.items.ItemSpeedloader;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import blusunrize.immersiveengineering.common.items.ItemFluorescentTube;
import net.minecraftforge.client.GuiIngameForge;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.OpenGlHelper;
import blusunrize.immersiveengineering.api.tool.ZoomHandler;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import blusunrize.immersiveengineering.client.render.TileRenderAutoWorkbench;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraftforge.client.event.RenderItemInFrameEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.audio.PositionedSoundRecord;
import blusunrize.immersiveengineering.common.util.sound.IEMuffledSound;
import net.minecraft.client.audio.ISound;
import blusunrize.immersiveengineering.common.util.sound.IEMuffledTickableSound;
import net.minecraft.client.audio.ITickableSound;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.inventory.EntityEquipmentSlot;
import blusunrize.immersiveengineering.common.items.ItemEarmuffs;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.client.gui.GuiRevolver;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.client.event.RenderTooltipEvent;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import blusunrize.immersiveengineering.client.gui.GuiBlastFurnace;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.network.MessageChemthrowerSwitch;
import blusunrize.immersiveengineering.common.items.ItemChemthrower;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageMagnetEquip;
import blusunrize.immersiveengineering.common.items.ItemIEShield;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.ItemStack;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import java.util.Set;
import net.minecraft.client.resources.IResourceManagerReloadListener;

public class ClientEventHandler implements IResourceManagerReloadListener
{
    private boolean shieldToggleButton;
    private int shieldToggleTimer;
    private static final String[] BULLET_TOOLTIP;
    public static Set<ImmersiveNetHandler.Connection> skyhookGrabableConnections;
    public static final Map<ImmersiveNetHandler.Connection, Pair<BlockPos, AtomicInteger>> FAILED_CONNECTIONS;
    private static double[][] rotationArrowCoords;
    private static double[][] rotationArrowQuads;
    private static float[][] arrowCoords;
    private static ItemStack sampleDrill;
    private static ItemStack coreSample;
    private boolean justLoggedIn;
    
    public ClientEventHandler() {
        this.shieldToggleButton = false;
        this.shieldToggleTimer = 0;
        this.justLoggedIn = false;
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        final TextureMap texturemap = Minecraft.func_71410_x().func_147117_R();
        for (int i = 0; i < ClientUtils.destroyBlockIcons.length; ++i) {
            ClientUtils.destroyBlockIcons[i] = texturemap.func_110572_b("minecraft:blocks/destroy_stage_" + i);
        }
        ImmersiveEngineering.proxy.clearRenderCaches();
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.side.isClient() && event.player != null && event.player == ClientUtils.mc().func_175606_aa() && event.phase == TickEvent.Phase.END) {
            if (this.shieldToggleTimer > 0) {
                --this.shieldToggleTimer;
            }
            if (ClientProxy.keybind_magnetEquip.func_151470_d() && !this.shieldToggleButton) {
                if (this.shieldToggleTimer <= 0) {
                    this.shieldToggleTimer = 7;
                }
                else {
                    final EntityPlayer player = event.player;
                    final ItemStack held = player.func_184586_b(EnumHand.OFF_HAND);
                    if (!held.func_190926_b() && held.func_77973_b() instanceof ItemIEShield) {
                        if (((ItemIEShield)held.func_77973_b()).getUpgrades(held).func_74767_n("magnet") && ((ItemIEShield)held.func_77973_b()).getUpgrades(held).func_74764_b("prevSlot")) {
                            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageMagnetEquip(-1));
                        }
                    }
                    else {
                        for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
                            final ItemStack s = (ItemStack)player.field_71071_by.field_70462_a.get(i);
                            if (!s.func_190926_b() && s.func_77973_b() instanceof ItemIEShield && ((ItemIEShield)s.func_77973_b()).getUpgrades(s).func_74767_n("magnet")) {
                                ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageMagnetEquip(i));
                            }
                        }
                    }
                }
            }
            if (this.shieldToggleButton != ClientUtils.mc().field_71474_y.field_74368_y.func_151470_d()) {
                this.shieldToggleButton = ClientUtils.mc().field_71474_y.field_74368_y.func_151470_d();
            }
            if (ClientProxy.keybind_chemthrowerSwitch.func_151468_f()) {
                final ItemStack held2 = event.player.func_184586_b(EnumHand.MAIN_HAND);
                if (held2.func_77973_b() instanceof ItemChemthrower && ((ItemChemthrower)held2.func_77973_b()).getUpgrades(held2).func_74767_n("multitank")) {
                    ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageChemthrowerSwitch(true));
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        ClientEventHandler.FAILED_CONNECTIONS.entrySet().removeIf(entry -> ((AtomicInteger)entry.getValue().getValue()).decrementAndGet() <= 0);
    }
    
    @SubscribeEvent
    public void onItemTooltip(final ItemTooltipEvent event) {
        if (event.getItemStack() == null || event.getItemStack().func_190926_b()) {
            return;
        }
        if (event.getItemStack().hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)event.getItemStack().getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            final ItemStack shader = (wrapper != null) ? wrapper.getShaderItem() : null;
            if (!shader.func_190926_b()) {
                event.getToolTip().add(TextFormatting.DARK_GRAY + shader.func_82833_r());
            }
        }
        if (ItemNBTHelper.hasKey(event.getItemStack(), "IE:Earmuffs")) {
            final ItemStack earmuffs = ItemNBTHelper.getItemStack(event.getItemStack(), "IE:Earmuffs");
            if (!earmuffs.func_190926_b()) {
                event.getToolTip().add(TextFormatting.GRAY + earmuffs.func_82833_r());
            }
        }
        if (ItemNBTHelper.hasKey(event.getItemStack(), "IE:Powerpack")) {
            final ItemStack powerpack = ItemNBTHelper.getItemStack(event.getItemStack(), "IE:Powerpack");
            if (!powerpack.func_190926_b()) {
                event.getToolTip().add(TextFormatting.GRAY + powerpack.func_82833_r());
                event.getToolTip().add(TextFormatting.GRAY.toString() + EnergyHelper.getEnergyStored(powerpack) + "/" + EnergyHelper.getMaxEnergyStored(powerpack) + " IF");
            }
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && ClientUtils.mc().field_71462_r != null && ClientUtils.mc().field_71462_r instanceof GuiBlastFurnace && BlastFurnaceRecipe.isValidBlastFuel(event.getItemStack())) {
            event.getToolTip().add(TextFormatting.GRAY + I18n.func_135052_a("desc.immersiveengineering.info.blastFuelTime", new Object[] { BlastFurnaceRecipe.getBlastFuelTime(event.getItemStack()) }));
        }
        if (Config.IEConfig.oreTooltips && event.getFlags().func_194127_a()) {
            for (final int oid : OreDictionary.getOreIDs(event.getItemStack())) {
                event.getToolTip().add(TextFormatting.GRAY + OreDictionary.getOreName(oid));
            }
        }
        if (event.getItemStack().func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
            for (final String s : ClientEventHandler.BULLET_TOOLTIP) {
                event.getToolTip().add(s);
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderTooltip(final RenderTooltipEvent.PostText event) {
        final ItemStack stack = event.getStack();
        if (stack.func_77973_b() instanceof IEItemInterfaces.IBulletContainer) {
            final NonNullList<ItemStack> bullets = ((IEItemInterfaces.IBulletContainer)stack.func_77973_b()).getBullets(stack, true);
            if (bullets != null) {
                final int bulletAmount = ((IEItemInterfaces.IBulletContainer)stack.func_77973_b()).getBulletCount(stack);
                final int line = event.getLines().size() - Utils.findSequenceInList(event.getLines(), ClientEventHandler.BULLET_TOOLTIP, (s, s2) -> s.equals(s2.substring(2)));
                final int currentX = event.getX();
                final int currentY = (line > 0) ? (event.getY() + (event.getHeight() + 1 - line * 10)) : (event.getY() - 42);
                GlStateManager.func_179094_E();
                GlStateManager.func_179147_l();
                GlStateManager.func_179091_B();
                GlStateManager.func_179109_b((float)currentX, (float)currentY, 700.0f);
                GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                GuiRevolver.drawExternalGUI(bullets, bulletAmount);
                GlStateManager.func_179101_C();
                GlStateManager.func_179121_F();
            }
        }
    }
    
    @SubscribeEvent
    public void onPlaySound(final PlaySoundEvent event) {
        if (event.getSound() == null || event.getSound().func_184365_d() == null) {
            return;
        }
        if (!ItemEarmuffs.affectedSoundCategories.contains(event.getSound().func_184365_d().func_187948_a())) {
            return;
        }
        if (ClientUtils.mc().field_71439_g != null && !ClientUtils.mc().field_71439_g.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b()) {
            ItemStack earmuffs = ClientUtils.mc().field_71439_g.func_184582_a(EntityEquipmentSlot.HEAD);
            if (ItemNBTHelper.hasKey(earmuffs, "IE:Earmuffs")) {
                earmuffs = ItemNBTHelper.getItemStack(earmuffs, "IE:Earmuffs");
            }
            if (!earmuffs.func_190926_b() && IEContent.itemEarmuffs.equals(earmuffs.func_77973_b()) && !ItemNBTHelper.getBoolean(earmuffs, "IE:Earmuffs:Cat_" + event.getSound().func_184365_d().func_187948_a())) {
                for (final String blacklist : Config.IEConfig.Tools.earDefenders_SoundBlacklist) {
                    if (blacklist != null && blacklist.equalsIgnoreCase(event.getSound().func_147650_b().toString())) {
                        return;
                    }
                }
                if (event.getSound() instanceof ITickableSound) {
                    event.setResultSound((ISound)new IEMuffledTickableSound((ITickableSound)event.getSound(), ItemEarmuffs.getVolumeMod(earmuffs)));
                }
                else {
                    event.setResultSound((ISound)new IEMuffledSound(event.getSound(), ItemEarmuffs.getVolumeMod(earmuffs)));
                }
                if (event.getSound() instanceof PositionedSoundRecord) {
                    final BlockPos pos = new BlockPos((double)event.getSound().func_147649_g(), (double)event.getSound().func_147654_h(), (double)event.getSound().func_147651_i());
                    if (ClientUtils.mc().field_71438_f.field_147593_P.containsKey(pos)) {
                        ClientUtils.mc().field_71438_f.field_147593_P.put(pos, event.getResultSound());
                    }
                }
            }
        }
    }
    
    private void renderObstructingBlocks(final BufferBuilder bb, final Tessellator tes, final double dx, final double dy, final double dz) {
        bb.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        for (final Map.Entry<ImmersiveNetHandler.Connection, Pair<BlockPos, AtomicInteger>> entry : ClientEventHandler.FAILED_CONNECTIONS.entrySet()) {
            final BlockPos obstruction = (BlockPos)entry.getValue().getKey();
            bb.func_178969_c(obstruction.func_177958_n() - dx, obstruction.func_177956_o() - dy, obstruction.func_177952_p() - dz);
            final double eps = 0.001;
            ClientUtils.renderBox(bb, -0.001, -0.001, -0.001, 1.001, 1.001, 1.001);
        }
        bb.func_178969_c(0.0, 0.0, 0.0);
        tes.func_78381_a();
    }
    
    @SubscribeEvent
    public void onRenderItemFrame(final RenderItemInFrameEvent event) {
        if (!event.getItem().func_190926_b() && event.getItem().func_77973_b() instanceof ItemEngineersBlueprint) {
            final double playerDistanceSq = ClientUtils.mc().field_71439_g.func_174818_b(event.getEntityItemFrame().func_180425_c());
            if (playerDistanceSq < 1000.0) {
                final BlueprintCraftingRecipe[] recipes = BlueprintCraftingRecipe.findRecipes(ItemNBTHelper.getString(event.getItem(), "blueprint"));
                if (recipes != null && recipes.length > 0) {
                    final int i = event.getEntityItemFrame().func_82333_j();
                    final BlueprintCraftingRecipe recipe = recipes[i % recipes.length];
                    final TileRenderAutoWorkbench.BlueprintLines blueprint = (recipe == null) ? null : TileRenderAutoWorkbench.getBlueprintDrawable(recipe, event.getEntityItemFrame().func_130014_f_());
                    if (blueprint != null) {
                        GlStateManager.func_179114_b(-i * 45.0f, 0.0f, 0.0f, 1.0f);
                        ClientUtils.bindTexture("immersiveengineering:textures/models/blueprint_frame.png");
                        GlStateManager.func_179137_b(-0.5, 0.5, -0.001);
                        ClientUtils.drawTexturedRect(0.125f, -0.875f, 0.75f, 0.75f, 1.0, 0.0, 1.0, 0.0);
                        final float lineWidth = (playerDistanceSq < 3.0) ? 3.0f : ((playerDistanceSq < 25.0) ? 2.0f : ((playerDistanceSq < 40.0) ? 1.0f : 0.5f));
                        GlStateManager.func_179137_b(0.75, -0.25, -0.002);
                        GlStateManager.func_179129_p();
                        GlStateManager.func_179090_x();
                        GlStateManager.func_179147_l();
                        final float scale = 0.0375f / (blueprint.getTextureScale() / 16.0f);
                        GlStateManager.func_179152_a(-scale, -scale, scale);
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        blueprint.draw(lineWidth);
                        GlStateManager.func_179152_a(1.0f / scale, -1.0f / scale, 1.0f / scale);
                        GlStateManager.func_179141_d();
                        GlStateManager.func_179098_w();
                        GlStateManager.func_179089_o();
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderOverlayPre(final RenderGameOverlayEvent.Pre event) {
        if (ZoomHandler.isZooming && event.getType() == RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
            event.setCanceled(true);
            if (ZoomHandler.isZooming) {
                ClientUtils.bindTexture("immersiveengineering:textures/gui/scope.png");
                final int width = event.getResolution().func_78326_a();
                final int height = event.getResolution().func_78328_b();
                final int resMin = Math.min(width, height);
                final float offsetX = (width - resMin) / 2.0f;
                final float offsetY = (height - resMin) / 2.0f;
                if (resMin == width) {
                    ClientUtils.drawColouredRect(0, 0, width, (int)offsetY + 1, -16777216);
                    ClientUtils.drawColouredRect(0, (int)offsetY + resMin, width, (int)offsetY + 1, -16777216);
                }
                else {
                    ClientUtils.drawColouredRect(0, 0, (int)offsetX + 1, height, -16777216);
                    ClientUtils.drawColouredRect((int)offsetX + resMin, 0, (int)offsetX + 1, height, -16777216);
                }
                GlStateManager.func_179147_l();
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                GlStateManager.func_179109_b(offsetX, offsetY, 0.0f);
                ClientUtils.drawTexturedRect(0.0f, 0.0f, (float)resMin, (float)resMin, 0.0, 1.0, 0.0, 1.0);
                ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
                ClientUtils.drawTexturedRect(0.8515625f * resMin, 0.25f * resMin, 0.09375f * resMin, 0.5f * resMin, 0.25, 0.34375, 0.375, 0.875);
                final ItemStack equipped = ClientUtils.mc().field_71439_g.func_184586_b(EnumHand.MAIN_HAND);
                if (!equipped.func_190926_b() && equipped.func_77973_b() instanceof ZoomHandler.IZoomTool) {
                    final ZoomHandler.IZoomTool tool = (ZoomHandler.IZoomTool)equipped.func_77973_b();
                    final float[] steps = tool.getZoomSteps(equipped, (EntityPlayer)ClientUtils.mc().field_71439_g);
                    if (steps != null && steps.length > 1) {
                        int curStep = -1;
                        float dist = 0.0f;
                        float totalOffset = 0.0f;
                        final float stepLength = 118.0f / steps.length;
                        final float stepOffset = (stepLength - 7.0f) / 2.0f;
                        GlStateManager.func_179109_b(0.87109375f * resMin, 0.25f * resMin, 0.0f);
                        GlStateManager.func_179109_b(0.0f, (5.0f + stepOffset) / 256.0f * resMin, 0.0f);
                        for (int i = 0; i < steps.length; ++i) {
                            ClientUtils.drawTexturedRect(0.0f, 0.0f, 0.03125f * resMin, 0.02734375f * resMin, 0.34375, 0.375, 0.375, 0.40234375);
                            GlStateManager.func_179109_b(0.0f, stepLength / 256.0f * resMin, 0.0f);
                            totalOffset += stepLength;
                            if (curStep == -1 || Math.abs(steps[i] - ZoomHandler.fovZoom) < dist) {
                                curStep = i;
                                dist = Math.abs(steps[i] - ZoomHandler.fovZoom);
                            }
                        }
                        GlStateManager.func_179109_b(0.0f, -totalOffset / 256.0f * resMin, 0.0f);
                        if (curStep >= 0 && curStep < steps.length) {
                            GlStateManager.func_179109_b(0.0234375f * resMin, curStep * stepLength / 256.0f * resMin, 0.0f);
                            ClientUtils.drawTexturedRect(0.0f, 0.0f, 0.03125f * resMin, 0.02734375f * resMin, 0.34375, 0.3828125, 0.40234375, 0.4296875);
                            ClientUtils.font().func_78276_b(1.0f / steps[curStep] + "x", (int)(0.0625f * resMin), 0, 16777215);
                            GlStateManager.func_179109_b(-0.0234375f * resMin, -curStep * stepLength / 256.0f * resMin, 0.0f);
                        }
                        GlStateManager.func_179109_b(0.0f, -((5.0f + stepOffset) / 256.0f * resMin), 0.0f);
                        GlStateManager.func_179109_b(-0.87109375f * resMin, -0.25f * resMin, 0.0f);
                    }
                }
                GlStateManager.func_179109_b(-offsetX, -offsetY, 0.0f);
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderOverlayPost(final RenderGameOverlayEvent.Post event) {
        if (ClientUtils.mc().field_71439_g != null && event.getType() == RenderGameOverlayEvent.ElementType.TEXT) {
            final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
            for (final EnumHand hand : EnumHand.values()) {
                if (!player.func_184586_b(hand).func_190926_b()) {
                    final ItemStack equipped = player.func_184586_b(hand);
                    if (OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemTool, 1, 2), equipped, false) || equipped.func_77973_b() instanceof IWireCoil) {
                        if (ItemNBTHelper.hasKey(equipped, "linkingPos")) {
                            final int[] link = ItemNBTHelper.getIntArray(equipped, "linkingPos");
                            if (link != null && link.length > 3) {
                                final String s = I18n.func_135052_a("desc.immersiveengineering.info.attachedTo", new Object[] { link[1], link[2], link[3] });
                                int col = WireType.ELECTRUM.getColour(null);
                                if (equipped.func_77973_b() instanceof IWireCoil) {
                                    final RayTraceResult rtr = ClientUtils.mc().field_71476_x;
                                    final double d = (rtr != null && rtr.func_178782_a() != null) ? rtr.func_178782_a().func_177954_c((double)link[1], (double)link[2], (double)link[3]) : player.func_70092_e((double)link[1], (double)link[2], (double)link[3]);
                                    final int max = ((IWireCoil)equipped.func_77973_b()).getWireType(equipped).getMaxLength();
                                    if (d > max * max) {
                                        col = 14496563;
                                    }
                                }
                                ClientUtils.font().func_175065_a(s, (float)(event.getResolution().func_78326_a() / 2 - ClientUtils.font().func_78256_a(s) / 2), (float)(event.getResolution().func_78328_b() - GuiIngameForge.left_height - 20), col, true);
                            }
                        }
                    }
                    else if (OreDictionary.itemMatches(equipped, new ItemStack((Item)IEContent.itemFluorescentTube), false)) {
                        final String s2 = I18n.func_135052_a("desc.immersiveengineering.info.colour", new Object[] { "#" + ItemFluorescentTube.hexColorString(equipped) });
                        ClientUtils.font().func_175065_a(s2, (float)(event.getResolution().func_78326_a() / 2 - ClientUtils.font().func_78256_a(s2) / 2), (float)(event.getResolution().func_78328_b() - GuiIngameForge.left_height - 20), ItemFluorescentTube.getRGBInt(equipped, 1.0f), true);
                    }
                    else if (equipped.func_77973_b() instanceof ItemRevolver || equipped.func_77973_b() instanceof ItemSpeedloader) {
                        final NonNullList<ItemStack> bullets = ((IEItemInterfaces.IBulletContainer)equipped.func_77973_b()).getBullets(equipped, true);
                        if (bullets != null) {
                            final int bulletAmount = ((IEItemInterfaces.IBulletContainer)equipped.func_77973_b()).getBulletCount(equipped);
                            final EnumHandSide side = (hand == EnumHand.MAIN_HAND) ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
                            final boolean right = side == EnumHandSide.RIGHT;
                            final float dx = right ? ((float)(event.getResolution().func_78326_a() - 32 - 48)) : 48.0f;
                            final float dy = (float)(event.getResolution().func_78328_b() - 64);
                            GlStateManager.func_179094_E();
                            GlStateManager.func_179091_B();
                            GlStateManager.func_179147_l();
                            GlStateManager.func_179109_b(dx, dy, 0.0f);
                            GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                            GuiRevolver.drawExternalGUI(bullets, bulletAmount);
                            if (equipped.func_77973_b() instanceof ItemRevolver) {
                                final int cd = ((ItemRevolver)equipped.func_77973_b()).getShootCooldown(equipped);
                                final float cdMax = (float)((ItemRevolver)equipped.func_77973_b()).getMaxShootCooldown(equipped);
                                final float cooldown = 1.0f - cd / cdMax;
                                if (cooldown > 0.0f) {
                                    GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
                                    GlStateManager.func_179109_b(-dx, -dy, 0.0f);
                                    GlStateManager.func_179109_b((float)(event.getResolution().func_78326_a() / 2 + (right ? 1 : -6)), (float)(event.getResolution().func_78328_b() / 2 - 7), 0.0f);
                                    final float h1 = (cooldown > 0.33) ? 0.5f : (cooldown * 1.5f);
                                    final float h2 = cooldown;
                                    final float x2 = (cooldown < 0.75) ? 1.0f : (4.0f * (1.0f - cooldown));
                                    final float uMin = (88.0f + (right ? 0.0f : (7.0f * x2))) / 256.0f;
                                    final float uMax = (88.0f + (right ? (7.0f * x2) : 0.0f)) / 256.0f;
                                    final float vMin1 = (112.0f + (right ? h1 : h2) * 15.0f) / 256.0f;
                                    final float vMin2 = (112.0f + (right ? h2 : h1) * 15.0f) / 256.0f;
                                    ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
                                    final Tessellator tessellator = Tessellator.func_178181_a();
                                    final BufferBuilder worldrenderer = tessellator.func_178180_c();
                                    worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                                    worldrenderer.func_181662_b((double)((right ? 0.0f : (1.0f - x2)) * 7.0f), 15.0, 0.0).func_187315_a((double)uMin, 0.49609375).func_181675_d();
                                    worldrenderer.func_181662_b((double)((right ? x2 : 1.0f) * 7.0f), 15.0, 0.0).func_187315_a((double)uMax, 0.49609375).func_181675_d();
                                    worldrenderer.func_181662_b((double)((right ? x2 : 1.0f) * 7.0f), (double)((right ? h2 : h1) * 15.0f), 0.0).func_187315_a((double)uMax, (double)vMin2).func_181675_d();
                                    worldrenderer.func_181662_b((double)((right ? 0.0f : (1.0f - x2)) * 7.0f), (double)((right ? h1 : h2) * 15.0f), 0.0).func_187315_a((double)uMin, (double)vMin1).func_181675_d();
                                    tessellator.func_78381_a();
                                }
                            }
                            RenderHelper.func_74518_a();
                            GlStateManager.func_179084_k();
                            GlStateManager.func_179121_F();
                        }
                    }
                    else if (equipped.func_77973_b() instanceof ItemRailgun) {
                        final int duration = 72000 - ((player.func_184587_cr() && player.func_184600_cs() == hand) ? player.func_184605_cv() : 0);
                        final int chargeTime = ((ItemRailgun)equipped.func_77973_b()).getChargeTime(equipped);
                        final int chargeLevel = (duration < 72000) ? Math.min(99, (int)(duration / (float)chargeTime * 100.0f)) : 0;
                        final float scale = 2.0f;
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b((float)(event.getResolution().func_78326_a() - 80), (float)(event.getResolution().func_78328_b() - 30), 0.0f);
                        GlStateManager.func_179152_a(scale, scale, 1.0f);
                        ClientProxy.nixieFont.func_175065_a(((chargeLevel < 10) ? "0" : "") + chargeLevel, 0.0f, 0.0f, 16750848, false);
                        GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f);
                        GlStateManager.func_179121_F();
                    }
                    else if ((equipped.func_77973_b() instanceof ItemDrill && equipped.func_77952_i() == 0) || equipped.func_77973_b() instanceof ItemChemthrower) {
                        final boolean drill = equipped.func_77973_b() instanceof ItemDrill;
                        ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        final float dx2 = (float)(event.getResolution().func_78326_a() - 16);
                        final float dy2 = (float)event.getResolution().func_78328_b();
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(dx2, dy2, 0.0f);
                        final int w = 31;
                        final int h3 = 62;
                        final double uMin2 = 0.69921875;
                        final double uMax2 = 0.8203125;
                        final double vMin3 = 0.03515625;
                        final double vMax = 0.27734375;
                        ClientUtils.drawTexturedRect(-24.0f, -68.0f, (float)w, (float)h3, uMin2, uMax2, vMin3, vMax);
                        GlStateManager.func_179109_b(-23.0f, -37.0f, 0.0f);
                        final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(equipped);
                        int capacity = -1;
                        if (handler != null) {
                            final IFluidTankProperties[] props = handler.getTankProperties();
                            if (props != null && props.length > 0) {
                                capacity = props[0].getCapacity();
                            }
                        }
                        if (capacity > -1) {
                            final FluidStack fuel = FluidUtil.getFluidContained(equipped);
                            int amount = (fuel != null) ? fuel.amount : 0;
                            if (!drill && player.func_184587_cr() && player.func_184600_cs() == hand) {
                                final int use = player.func_184612_cw();
                                amount -= use * Config.IEConfig.Tools.chemthrower_consumption;
                            }
                            final float cap = (float)capacity;
                            final float angle = 83.0f - 166 * amount / cap;
                            GlStateManager.func_179114_b(angle, 0.0f, 0.0f, 1.0f);
                            ClientUtils.drawTexturedRect(6.0f, -2.0f, 24.0f, 4.0f, 0.35546875, 0.48046875, 0.3125, 0.33984375);
                            GlStateManager.func_179114_b(-angle, 0.0f, 0.0f, 1.0f);
                            GlStateManager.func_179109_b(23.0f, 37.0f, 0.0f);
                            if (drill) {
                                ClientUtils.drawTexturedRect(-54.0f, -73.0f, 66.0f, 72.0f, 0.421875, 0.6796875, 0.015625, 0.296875);
                                final RenderItem ir = ClientUtils.mc().func_175599_af();
                                final ItemStack head = ((ItemDrill)equipped.func_77973_b()).getHead(equipped);
                                if (!head.func_190926_b()) {
                                    ir.func_175042_a(head, -51, -45);
                                    ir.func_180453_a(head.func_77973_b().getFontRenderer(head), head, -51, -45, (String)null);
                                    RenderHelper.func_74518_a();
                                }
                            }
                            else {
                                ClientUtils.drawTexturedRect(-41.0f, -73.0f, 53.0f, 72.0f, 0.03125, 0.23828125, 0.015625, 0.296875);
                                final boolean ignite = ItemNBTHelper.getBoolean(equipped, "ignite");
                                ClientUtils.drawTexturedRect(-32.0f, -43.0f, 12.0f, 12.0f, 0.2578125, 0.3046875, (ignite ? 21 : 9) / 256.0f, (ignite ? 33 : 21) / 256.0f);
                                ClientUtils.drawTexturedRect(-100.0f, -20.0f, 64.0f, 16.0f, 0.0, 0.25, 0.296875, 0.359375);
                                if (fuel != null) {
                                    final String name = ClientUtils.font().func_78269_a(fuel.getLocalizedName(), 50).trim();
                                    ClientUtils.font().func_78276_b(name, -68 - ClientUtils.font().func_78256_a(name) / 2, -15, 0);
                                }
                            }
                        }
                        GlStateManager.func_179121_F();
                    }
                    else if (equipped.func_77973_b() instanceof ItemIEShield) {
                        final NBTTagCompound upgrades = ((ItemIEShield)equipped.func_77973_b()).getUpgrades(equipped);
                        if (!upgrades.func_82582_d()) {
                            ClientUtils.bindTexture("immersiveengineering:textures/gui/hud_elements.png");
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            final boolean boundLeft = player.func_184591_cq() == EnumHandSide.RIGHT == (hand == EnumHand.OFF_HAND);
                            final float dx3 = boundLeft ? 16.0f : ((float)(event.getResolution().func_78326_a() - 16 - 64));
                            final float dy3 = (float)event.getResolution().func_78328_b();
                            GlStateManager.func_179094_E();
                            GlStateManager.func_179147_l();
                            GlStateManager.func_179109_b(dx3, dy3, 0.0f);
                            ClientUtils.drawTexturedRect(0.0f, -22.0f, 64.0f, 22.0f, 0.0, 0.25, 0.6875, 0.7734375);
                            if (upgrades.func_74767_n("flash")) {
                                ClientUtils.drawTexturedRect(11.0f, -38.0f, 16.0f, 16.0f, 0.04296875, 0.10546875, 0.625, 0.6875);
                                if (upgrades.func_74764_b("flash_cooldown")) {
                                    final float h4 = upgrades.func_74762_e("flash_cooldown") / 40.0f * 16.0f;
                                    ClientUtils.drawTexturedRect(11.0f, -22.0f - h4, 16.0f, h4, 0.04296875, 0.10546875, (214.0f - h4) / 256.0f, 0.8359375);
                                }
                            }
                            if (upgrades.func_74767_n("shock")) {
                                ClientUtils.drawTexturedRect(40.0f, -38.0f, 12.0f, 16.0f, 0.15625, 0.203125, 0.625, 0.6875);
                                if (upgrades.func_74764_b("shock_cooldown")) {
                                    final float h4 = upgrades.func_74762_e("shock_cooldown") / 40.0f * 16.0f;
                                    ClientUtils.drawTexturedRect(40.0f, -22.0f - h4, 12.0f, h4, 0.15625, 0.203125, (214.0f - h4) / 256.0f, 0.8359375);
                                }
                            }
                            GlStateManager.func_179084_k();
                            GlStateManager.func_179121_F();
                        }
                    }
                    final RayTraceResult mop = ClientUtils.mc().field_71476_x;
                    if (mop != null && mop.func_178782_a() != null) {
                        final TileEntity tileEntity = player.field_70170_p.func_175625_s(mop.func_178782_a());
                        if (OreDictionary.itemMatches(new ItemStack((Item)IEContent.itemTool, 1, 2), equipped, true)) {
                            final int col = Config.IEConfig.nixietubeFont ? 16750848 : 16777215;
                            String[] text = null;
                            if (tileEntity instanceof IFluxReceiver) {
                                final int maxStorage = ((IFluxReceiver)tileEntity).getMaxEnergyStored(mop.field_178784_b);
                                final int storage = ((IFluxReceiver)tileEntity).getEnergyStored(mop.field_178784_b);
                                if (maxStorage > 0) {
                                    text = I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { "<br>" + Utils.toScientificNotation(storage, "0##", 100000) + " / " + Utils.toScientificNotation(maxStorage, "0##", 100000) }).split("<br>");
                                }
                            }
                            else if (mop.field_72308_g instanceof IFluxReceiver) {
                                final int maxStorage = ((IFluxReceiver)mop.field_72308_g).getMaxEnergyStored(null);
                                final int storage = ((IFluxReceiver)mop.field_72308_g).getEnergyStored(null);
                                if (maxStorage > 0) {
                                    text = I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { "<br>" + Utils.toScientificNotation(storage, "0##", 100000) + " / " + Utils.toScientificNotation(maxStorage, "0##", 100000) }).split("<br>");
                                }
                            }
                            if (text != null) {
                                if (player.field_70170_p.func_82737_E() % 20L == 0L) {
                                    ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageRequestBlockUpdate(mop.func_178782_a()));
                                }
                                int i = 0;
                                for (final String s3 : text) {
                                    if (s3 != null) {
                                        final int w2 = ClientProxy.nixieFontOptional.func_78256_a(s3);
                                        ClientProxy.nixieFontOptional.func_175065_a(s3, (float)(event.getResolution().func_78326_a() / 2 - w2 / 2), (float)(event.getResolution().func_78328_b() / 2 - 4 - text.length * (ClientProxy.nixieFontOptional.field_78288_b + 2) + i++ * (ClientProxy.nixieFontOptional.field_78288_b + 2)), col, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (ClientUtils.mc().field_71476_x != null) {
                final boolean hammer = !player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b() && Utils.isHammer(player.func_184586_b(EnumHand.MAIN_HAND));
                final RayTraceResult mop2 = ClientUtils.mc().field_71476_x;
                if (mop2 != null && mop2.func_178782_a() != null) {
                    final TileEntity tileEntity2 = player.field_70170_p.func_175625_s(mop2.func_178782_a());
                    if (tileEntity2 instanceof IEBlockInterfaces.IBlockOverlayText) {
                        final IEBlockInterfaces.IBlockOverlayText overlayBlock = (IEBlockInterfaces.IBlockOverlayText)tileEntity2;
                        final String[] text2 = overlayBlock.getOverlayText((EntityPlayer)ClientUtils.mc().field_71439_g, mop2, hammer);
                        final boolean useNixie = overlayBlock.useNixieFont((EntityPlayer)ClientUtils.mc().field_71439_g, mop2);
                        if (text2 != null && text2.length > 0) {
                            final FontRenderer font = useNixie ? ClientProxy.nixieFontOptional : ClientUtils.font();
                            final int col = (useNixie && Config.IEConfig.nixietubeFont) ? 16750848 : 16777215;
                            int j = 0;
                            for (final String s4 : text2) {
                                if (s4 != null) {
                                    font.func_175065_a(s4, (float)(event.getResolution().func_78326_a() / 2 + 8), (float)(event.getResolution().func_78328_b() / 2 + 8 + j++ * font.field_78288_b), col, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onFogUpdate(final EntityViewRenderEvent.RenderFogEvent event) {
        if (event.getEntity() instanceof EntityLivingBase && ((EntityLivingBase)event.getEntity()).func_70660_b(IEPotions.flashed) != null) {
            final PotionEffect effect = ((EntityLivingBase)event.getEntity()).func_70660_b(IEPotions.flashed);
            final int timeLeft = effect.func_76459_b();
            final float saturation = 1.0f - timeLeft / (float)(80 + 40 * effect.func_76458_c());
            float f1 = -2.5f + 15.0f * saturation;
            if (timeLeft < 20) {
                f1 += event.getFarPlaneDistance() / 4.0f * (1.0f - timeLeft / 20.0f);
            }
            GlStateManager.func_187430_a(GlStateManager.FogMode.LINEAR);
            GlStateManager.func_179102_b(f1 * 0.25f);
            GlStateManager.func_179153_c(f1);
            GlStateManager.func_179095_a(0.125f);
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GlStateManager.func_187412_c(34138, 34139);
            }
        }
    }
    
    @SubscribeEvent
    public void onFogColourUpdate(final EntityViewRenderEvent.FogColors event) {
        if (event.getEntity() instanceof EntityLivingBase && ((EntityLivingBase)event.getEntity()).func_70660_b(IEPotions.flashed) != null) {
            event.setRed(1.0f);
            event.setGreen(1.0f);
            event.setBlue(1.0f);
        }
    }
    
    @SubscribeEvent
    public void onFOVUpdate(final FOVUpdateEvent event) {
        final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
        if (!player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b() && player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ZoomHandler.IZoomTool) {
            if (player.func_70093_af() && player.field_70122_E) {
                final ItemStack equipped = player.func_184586_b(EnumHand.MAIN_HAND);
                final ZoomHandler.IZoomTool tool = (ZoomHandler.IZoomTool)equipped.func_77973_b();
                if (tool.canZoom(equipped, player)) {
                    if (!ZoomHandler.isZooming) {
                        final float[] steps = tool.getZoomSteps(equipped, player);
                        if (steps != null && steps.length > 0) {
                            int curStep = -1;
                            float dist = 0.0f;
                            for (int i = 0; i < steps.length; ++i) {
                                if (curStep == -1 || Math.abs(steps[i] - ZoomHandler.fovZoom) < dist) {
                                    curStep = i;
                                    dist = Math.abs(steps[i] - ZoomHandler.fovZoom);
                                }
                            }
                            if (curStep != -1) {
                                ZoomHandler.fovZoom = steps[curStep];
                            }
                            else {
                                ZoomHandler.fovZoom = event.getFov();
                            }
                        }
                        ZoomHandler.isZooming = true;
                    }
                    event.setNewfov(ZoomHandler.fovZoom);
                }
                else if (ZoomHandler.isZooming) {
                    ZoomHandler.isZooming = false;
                }
            }
            else if (ZoomHandler.isZooming) {
                ZoomHandler.isZooming = false;
            }
        }
        else if (ZoomHandler.isZooming) {
            ZoomHandler.isZooming = false;
        }
        if (player.func_70660_b(IEPotions.concreteFeet) != null) {
            event.setNewfov(1.0f);
        }
    }
    
    @SubscribeEvent
    public void onMouseEvent(final MouseEvent event) {
        if (event.getDwheel() != 0) {
            final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
            if (!player.func_184586_b(EnumHand.MAIN_HAND).func_190926_b() && player.func_70093_af()) {
                final ItemStack equipped = player.func_184586_b(EnumHand.MAIN_HAND);
                if (equipped.func_77973_b() instanceof ZoomHandler.IZoomTool) {
                    final ZoomHandler.IZoomTool tool = (ZoomHandler.IZoomTool)equipped.func_77973_b();
                    if (tool.canZoom(equipped, player)) {
                        final float[] steps = tool.getZoomSteps(equipped, player);
                        if (steps != null && steps.length > 0) {
                            int curStep = -1;
                            float dist = 0.0f;
                            for (int i = 0; i < steps.length; ++i) {
                                if (curStep == -1 || Math.abs(steps[i] - ZoomHandler.fovZoom) < dist) {
                                    curStep = i;
                                    dist = Math.abs(steps[i] - ZoomHandler.fovZoom);
                                }
                            }
                            if (curStep != -1) {
                                final int newStep = curStep + ((event.getDwheel() > 0) ? -1 : 1);
                                if (newStep >= 0 && newStep < steps.length) {
                                    ZoomHandler.fovZoom = steps[newStep];
                                }
                                event.setCanceled(true);
                            }
                        }
                    }
                }
                if (Config.IEConfig.Tools.chemthrower_scroll && equipped.func_77973_b() instanceof ItemChemthrower && ((ItemChemthrower)equipped.func_77973_b()).getUpgrades(equipped).func_74767_n("multitank")) {
                    ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageChemthrowerSwitch(event.getDwheel() < 0));
                    event.setCanceled(true);
                }
                if (equipped.func_77973_b() instanceof ItemRevolver) {
                    ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageRevolverRotate(event.getDwheel() < 0));
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onKey(final GuiScreenEvent.MouseInputEvent.Pre event) {
        if (event.getGui() instanceof GuiToolbox && Mouse.getEventButton() == 2) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void renderAdditionalBlockBounds(final DrawBlockHighlightEvent event) {
        if (event.getSubID() == 0 && event.getTarget().field_72313_a == RayTraceResult.Type.BLOCK) {
            final float f1 = 0.002f;
            final double px = -TileEntityRendererDispatcher.field_147554_b;
            final double py = -TileEntityRendererDispatcher.field_147555_c;
            final double pz = -TileEntityRendererDispatcher.field_147552_d;
            final TileEntity tile = event.getPlayer().field_70170_p.func_175625_s(event.getTarget().func_178782_a());
            final ItemStack stack = event.getPlayer().func_184586_b(EnumHand.MAIN_HAND);
            if (tile instanceof IEBlockInterfaces.IAdvancedSelectionBounds) {
                final IEBlockInterfaces.IAdvancedSelectionBounds iasb = (IEBlockInterfaces.IAdvancedSelectionBounds)tile;
                final List<AxisAlignedBB> boxes = iasb.getAdvancedSelectionBounds();
                if (boxes != null && !boxes.isEmpty()) {
                    GlStateManager.func_179147_l();
                    GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                    GlStateManager.func_187441_d(2.0f);
                    GlStateManager.func_179090_x();
                    GlStateManager.func_179132_a(false);
                    final ArrayList<AxisAlignedBB> additionalBoxes = new ArrayList<AxisAlignedBB>();
                    AxisAlignedBB overrideBox = null;
                    for (final AxisAlignedBB aabb : boxes) {
                        if (aabb != null && iasb.isOverrideBox(aabb, event.getPlayer(), event.getTarget(), additionalBoxes)) {
                            overrideBox = aabb;
                        }
                    }
                    if (overrideBox != null) {
                        RenderGlobal.func_189697_a(overrideBox.func_186662_g((double)f1).func_72317_d(px, py, pz), 0.0f, 0.0f, 0.0f, 0.4f);
                    }
                    else {
                        for (final AxisAlignedBB aabb : additionalBoxes.isEmpty() ? boxes : additionalBoxes) {
                            RenderGlobal.func_189697_a(aabb.func_186662_g((double)f1).func_72317_d(px, py, pz), 0.0f, 0.0f, 0.0f, 0.4f);
                        }
                    }
                    GlStateManager.func_179132_a(true);
                    GlStateManager.func_179098_w();
                    GlStateManager.func_179084_k();
                    event.setCanceled(true);
                }
            }
            if (Utils.isHammer(stack) && tile instanceof TileEntityTurntable) {
                final BlockPos pos = event.getTarget().func_178782_a();
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_187441_d(2.0f);
                GlStateManager.func_179090_x();
                GlStateManager.func_179132_a(false);
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder BufferBuilder = tessellator.func_178180_c();
                final EnumFacing f2 = ((TileEntityTurntable)tile).getFacing();
                double tx = pos.func_177958_n() + 0.5;
                double ty = pos.func_177956_o() + 0.5;
                double tz = pos.func_177952_p() + 0.5;
                if (!event.getPlayer().field_70170_p.func_175623_d(pos.func_177972_a(f2))) {
                    tx += f2.func_82601_c();
                    ty += f2.func_96559_d();
                    tz += f2.func_82599_e();
                }
                BufferBuilder.func_178969_c(tx + px, ty + py, tz + pz);
                final double angle = -event.getPlayer().field_70173_aa % 80 / 40.0 * 3.141592653589793;
                drawRotationArrows(tessellator, BufferBuilder, f2, angle, ((TileEntityTurntable)tile).invert);
                BufferBuilder.func_178969_c(0.0, 0.0, 0.0);
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
            }
            final World world = event.getPlayer().field_70170_p;
            if (!stack.func_190926_b() && IEContent.blockConveyor.equals(Block.func_149634_a(stack.func_77973_b())) && event.getTarget().field_178784_b.func_176740_k() == EnumFacing.Axis.Y) {
                final EnumFacing side = event.getTarget().field_178784_b;
                final BlockPos pos2 = event.getTarget().func_178782_a();
                AxisAlignedBB targetedBB = world.func_180495_p(pos2).func_185918_c(world, pos2);
                if (targetedBB != null) {
                    targetedBB = targetedBB.func_72317_d((double)(-pos2.func_177958_n()), (double)(-pos2.func_177956_o()), (double)(-pos2.func_177952_p()));
                }
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_187441_d(2.0f);
                GlStateManager.func_179090_x();
                GlStateManager.func_179132_a(false);
                final Tessellator tessellator2 = Tessellator.func_178181_a();
                final BufferBuilder BufferBuilder2 = tessellator2.func_178180_c();
                BufferBuilder2.func_178969_c(pos2.func_177958_n() + px, pos2.func_177956_o() + py, pos2.func_177952_p() + pz);
                final double[][] points = new double[4][];
                if (side.func_176740_k() == EnumFacing.Axis.Y) {
                    points[0] = new double[] { 0.0f - f1, (side == EnumFacing.DOWN) ? (((targetedBB != null) ? targetedBB.field_72338_b : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72337_e : 1.0) + f1), 0.0f - f1 };
                    points[1] = new double[] { 1.0f + f1, (side == EnumFacing.DOWN) ? (((targetedBB != null) ? targetedBB.field_72338_b : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72337_e : 1.0) + f1), 1.0f + f1 };
                    points[2] = new double[] { 0.0f - f1, (side == EnumFacing.DOWN) ? (((targetedBB != null) ? targetedBB.field_72338_b : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72337_e : 1.0) + f1), 1.0f + f1 };
                    points[3] = new double[] { 1.0f + f1, (side == EnumFacing.DOWN) ? (((targetedBB != null) ? targetedBB.field_72338_b : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72337_e : 1.0) + f1), 0.0f - f1 };
                }
                else if (side.func_176740_k() == EnumFacing.Axis.Z) {
                    points[0] = new double[] { 1.0f + f1, 1.0f + f1, (side == EnumFacing.NORTH) ? (((targetedBB != null) ? targetedBB.field_72339_c : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72334_f : 1.0) + f1) };
                    points[1] = new double[] { 0.0f - f1, 0.0f - f1, (side == EnumFacing.NORTH) ? (((targetedBB != null) ? targetedBB.field_72339_c : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72334_f : 1.0) + f1) };
                    points[2] = new double[] { 0.0f - f1, 1.0f + f1, (side == EnumFacing.NORTH) ? (((targetedBB != null) ? targetedBB.field_72339_c : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72334_f : 1.0) + f1) };
                    points[3] = new double[] { 1.0f + f1, 0.0f - f1, (side == EnumFacing.NORTH) ? (((targetedBB != null) ? targetedBB.field_72339_c : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72334_f : 1.0) + f1) };
                }
                else {
                    points[0] = new double[] { (side == EnumFacing.WEST) ? (((targetedBB != null) ? targetedBB.field_72340_a : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72336_d : 1.0) + f1), 1.0f + f1, 1.0f + f1 };
                    points[1] = new double[] { (side == EnumFacing.WEST) ? (((targetedBB != null) ? targetedBB.field_72340_a : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72336_d : 1.0) + f1), 0.0f - f1, 0.0f - f1 };
                    points[2] = new double[] { (side == EnumFacing.WEST) ? (((targetedBB != null) ? targetedBB.field_72340_a : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72336_d : 1.0) + f1), 1.0f + f1, 0.0f - f1 };
                    points[3] = new double[] { (side == EnumFacing.WEST) ? (((targetedBB != null) ? targetedBB.field_72340_a : 0.0) - f1) : (((targetedBB != null) ? targetedBB.field_72336_d : 1.0) + f1), 0.0f - f1, 1.0f + f1 };
                }
                BufferBuilder2.func_181668_a(1, DefaultVertexFormats.field_181706_f);
                for (final double[] point : points) {
                    BufferBuilder2.func_181662_b(point[0], point[1], point[2]).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
                }
                tessellator2.func_78381_a();
                BufferBuilder2.func_181668_a(2, DefaultVertexFormats.field_181706_f);
                BufferBuilder2.func_181662_b(points[0][0], points[0][1], points[0][2]).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
                BufferBuilder2.func_181662_b(points[2][0], points[2][1], points[2][2]).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
                BufferBuilder2.func_181662_b(points[1][0], points[1][1], points[1][2]).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
                BufferBuilder2.func_181662_b(points[3][0], points[3][1], points[3][2]).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
                tessellator2.func_78381_a();
                final float xFromMid = (side.func_176740_k() == EnumFacing.Axis.X) ? 0.0f : ((float)event.getTarget().field_72307_f.field_72450_a - pos2.func_177958_n() - 0.5f);
                final float yFromMid = (side.func_176740_k() == EnumFacing.Axis.Y) ? 0.0f : ((float)event.getTarget().field_72307_f.field_72448_b - pos2.func_177956_o() - 0.5f);
                final float zFromMid = (side.func_176740_k() == EnumFacing.Axis.Z) ? 0.0f : ((float)event.getTarget().field_72307_f.field_72449_c - pos2.func_177952_p() - 0.5f);
                final float max = Math.max(Math.abs(yFromMid), Math.max(Math.abs(xFromMid), Math.abs(zFromMid)));
                final Vec3d dir = new Vec3d((max == Math.abs(xFromMid)) ? ((double)Math.signum(xFromMid)) : 0.0, (max == Math.abs(yFromMid)) ? ((double)Math.signum(yFromMid)) : 0.0, (max == Math.abs(zFromMid)) ? ((double)Math.signum(zFromMid)) : 0.0);
                if (dir != null) {
                    drawBlockOverlayArrow(tessellator2, BufferBuilder2, dir, side, targetedBB);
                }
                BufferBuilder2.func_178969_c(0.0, 0.0, 0.0);
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
            }
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemDrill && ((ItemDrill)stack.func_77973_b()).isEffective(world.func_180495_p(event.getTarget().func_178782_a()).func_185904_a())) {
                final ItemStack head = ((ItemDrill)stack.func_77973_b()).getHead(stack);
                if (!head.func_190926_b()) {
                    final ImmutableList<BlockPos> blocks = ((IDrillHead)head.func_77973_b()).getExtraBlocksDug(head, world, event.getPlayer(), event.getTarget());
                    drawAdditionalBlockbreak(event.getContext(), event.getPlayer(), event.getPartialTicks(), (Collection<BlockPos>)blocks);
                }
            }
        }
    }
    
    public static void drawRotationArrows(final Tessellator tessellator, final BufferBuilder BufferBuilder, final EnumFacing facing, final double rotation, final boolean flip) {
        final double cos = Math.cos(rotation);
        final double sin = Math.sin(rotation);
        BufferBuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        for (final double[] p : ClientEventHandler.rotationArrowCoords) {
            final double w = cos * p[0] + sin * p[1];
            final double h = -sin * p[0] + cos * p[1];
            final double xx = (facing.func_82601_c() < 0) ? -0.502 : ((facing.func_82601_c() > 0) ? 0.502 : (((facing.func_176740_k() == EnumFacing.Axis.Y ^ flip) ? -1 : 1) * facing.func_176743_c().func_179524_a() * h));
            final double yy = (facing.func_96559_d() < 0) ? -0.502 : ((facing.func_96559_d() > 0) ? 0.502 : w);
            final double zz = (facing.func_82599_e() < 0) ? -0.502 : ((facing.func_82599_e() > 0) ? 0.502 : ((facing.func_176740_k() == EnumFacing.Axis.X) ? ((flip ? 1 : -1) * facing.func_176743_c().func_179524_a() * h) : w));
            BufferBuilder.func_181662_b(xx, yy, zz).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        for (final double[] p : ClientEventHandler.rotationArrowCoords) {
            final double w = cos * p[0] + sin * p[1];
            final double h = -sin * p[0] + cos * p[1];
            final double xx = (facing.func_82601_c() < 0) ? -0.502 : ((facing.func_82601_c() > 0) ? 0.502 : (((facing.func_176740_k() == EnumFacing.Axis.Y ^ flip) ? 1 : -1) * facing.func_176743_c().func_179524_a() * h));
            final double yy = (facing.func_96559_d() < 0) ? -0.502 : ((facing.func_96559_d() > 0) ? 0.502 : (-w));
            final double zz = (facing.func_82599_e() < 0) ? -0.502 : ((facing.func_82599_e() > 0) ? 0.502 : ((facing.func_176740_k() == EnumFacing.Axis.X) ? ((flip ? -1 : 1) * facing.func_176743_c().func_179524_a() * h) : (-w)));
            BufferBuilder.func_181662_b(xx, yy, zz).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(8, DefaultVertexFormats.field_181706_f);
        for (final double[] p : ClientEventHandler.rotationArrowQuads) {
            final double w = cos * p[0] + sin * p[1];
            final double h = -sin * p[0] + cos * p[1];
            final double xx = (facing.func_82601_c() < 0) ? -0.502 : ((facing.func_82601_c() > 0) ? 0.502 : (((facing.func_176740_k() == EnumFacing.Axis.Y ^ flip) ? -1 : 1) * facing.func_176743_c().func_179524_a() * h));
            final double yy = (facing.func_96559_d() < 0) ? -0.502 : ((facing.func_96559_d() > 0) ? 0.502 : w);
            final double zz = (facing.func_82599_e() < 0) ? -0.502 : ((facing.func_82599_e() > 0) ? 0.502 : ((facing.func_176740_k() == EnumFacing.Axis.X) ? ((flip ? 1 : -1) * facing.func_176743_c().func_179524_a() * h) : w));
            BufferBuilder.func_181662_b(xx, yy, zz).func_181666_a(Lib.COLOUR_F_ImmersiveOrange[0], Lib.COLOUR_F_ImmersiveOrange[1], Lib.COLOUR_F_ImmersiveOrange[2], 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(8, DefaultVertexFormats.field_181706_f);
        for (final double[] p : ClientEventHandler.rotationArrowQuads) {
            final double w = cos * p[0] + sin * p[1];
            final double h = -sin * p[0] + cos * p[1];
            final double xx = (facing.func_82601_c() < 0) ? -0.502 : ((facing.func_82601_c() > 0) ? 0.502 : (((facing.func_176740_k() == EnumFacing.Axis.Y ^ flip) ? 1 : -1) * facing.func_176743_c().func_179524_a() * h));
            final double yy = (facing.func_96559_d() < 0) ? -0.502 : ((facing.func_96559_d() > 0) ? 0.502 : (-w));
            final double zz = (facing.func_82599_e() < 0) ? -0.502 : ((facing.func_82599_e() > 0) ? 0.502 : ((facing.func_176740_k() == EnumFacing.Axis.X) ? ((flip ? -1 : 1) * facing.func_176743_c().func_179524_a() * h) : (-w)));
            BufferBuilder.func_181662_b(xx, yy, zz).func_181666_a(Lib.COLOUR_F_ImmersiveOrange[0], Lib.COLOUR_F_ImmersiveOrange[1], Lib.COLOUR_F_ImmersiveOrange[2], 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    public static void drawBlockOverlayArrow(final Tessellator tessellator, final BufferBuilder BufferBuilder, Vec3d directionVec, final EnumFacing side, final AxisAlignedBB targetedBB) {
        final Vec3d[] translatedPositions = new Vec3d[ClientEventHandler.arrowCoords.length];
        final Matrix4 mat = new Matrix4();
        final Vec3d defaultDir = (side.func_176740_k() == EnumFacing.Axis.Y) ? new Vec3d(0.0, 0.0, 1.0) : new Vec3d(0.0, 1.0, 0.0);
        directionVec = directionVec.func_72432_b();
        final double angle = Math.acos(defaultDir.func_72430_b(directionVec));
        final Vec3d axis = defaultDir.func_72431_c(directionVec);
        mat.rotate(angle, axis.field_72450_a, axis.field_72448_b, axis.field_72449_c);
        if (side != null) {
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                mat.rotate(1.5707963267948966, 1.0, 0.0, 0.0).rotate(3.141592653589793, 0.0, 1.0, 0.0);
            }
            else if (side.func_176740_k() == EnumFacing.Axis.X) {
                mat.rotate(1.5707963267948966, 0.0, 0.0, 1.0).rotate(1.5707963267948966, 0.0, 1.0, 0.0);
            }
        }
        for (int i = 0; i < translatedPositions.length; ++i) {
            Vec3d vec = mat.apply(new Vec3d((double)ClientEventHandler.arrowCoords[i][0], 0.0, (double)ClientEventHandler.arrowCoords[i][1])).func_72441_c(0.5, 0.5, 0.5);
            if (side != null && targetedBB != null) {
                vec = new Vec3d((side == EnumFacing.WEST) ? (targetedBB.field_72340_a - 0.002) : ((side == EnumFacing.EAST) ? (targetedBB.field_72336_d + 0.002) : vec.field_72450_a), (side == EnumFacing.DOWN) ? (targetedBB.field_72338_b - 0.002) : ((side == EnumFacing.UP) ? (targetedBB.field_72337_e + 0.002) : vec.field_72448_b), (side == EnumFacing.NORTH) ? (targetedBB.field_72339_c - 0.002) : ((side == EnumFacing.SOUTH) ? (targetedBB.field_72334_f + 0.002) : vec.field_72449_c));
            }
            translatedPositions[i] = vec;
        }
        BufferBuilder.func_181668_a(6, DefaultVertexFormats.field_181706_f);
        for (final Vec3d point : translatedPositions) {
            BufferBuilder.func_181662_b(point.field_72450_a, point.field_72448_b, point.field_72449_c).func_181666_a(Lib.COLOUR_F_ImmersiveOrange[0], Lib.COLOUR_F_ImmersiveOrange[1], Lib.COLOUR_F_ImmersiveOrange[2], 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
        BufferBuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        for (final Vec3d point : translatedPositions) {
            BufferBuilder.func_181662_b(point.field_72450_a, point.field_72448_b, point.field_72449_c).func_181666_a(0.0f, 0.0f, 0.0f, 0.4f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    public static void drawAdditionalBlockbreak(final RenderGlobal context, final EntityPlayer player, final float partialTicks, final Collection<BlockPos> blocks) {
        for (final BlockPos pos : blocks) {
            context.func_72731_b(player, new RayTraceResult(new Vec3d(0.0, 0.0, 0.0), (EnumFacing)null, pos), 0, partialTicks);
        }
        final PlayerControllerMP controllerMP = ClientUtils.mc().field_71442_b;
        if (controllerMP.field_78778_j) {
            ClientUtils.drawBlockDamageTexture(ClientUtils.tes(), ClientUtils.tes().func_178180_c(), (Entity)player, partialTicks, player.field_70170_p, blocks);
        }
    }
    
    @SubscribeEvent
    public void onRenderWorldLastEvent(final RenderWorldLastEvent event) {
        final EntityPlayer player = (EntityPlayer)ClientUtils.mc().field_71439_g;
        int[] chunkBorders = null;
        if (ClientEventHandler.sampleDrill.func_190926_b()) {
            ClientEventHandler.sampleDrill = new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.SAMPLE_DRILL.getMeta());
        }
        if (ClientEventHandler.coreSample.func_190926_b()) {
            ClientEventHandler.coreSample = new ItemStack((Item)IEContent.itemCoresample);
        }
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack heldItem = player.func_184586_b(hand);
            if (OreDictionary.itemMatches(ClientEventHandler.sampleDrill, heldItem, true)) {
                chunkBorders = new int[] { (int)player.field_70165_t >> 4 << 4, (int)player.field_70161_v >> 4 << 4 };
                break;
            }
            if (OreDictionary.itemMatches(ClientEventHandler.coreSample, heldItem, true) && ItemNBTHelper.hasKey(heldItem, "coords")) {
                final int[] coords = ItemNBTHelper.getIntArray(heldItem, "coords");
                if (coords[0] == player.func_130014_f_().field_73011_w.getDimension()) {
                    chunkBorders = new int[] { coords[1] << 4, coords[2] << 4 };
                    break;
                }
            }
        }
        if (chunkBorders == null && ClientUtils.mc().field_71476_x != null && ClientUtils.mc().field_71476_x.field_72313_a == RayTraceResult.Type.BLOCK && ClientUtils.mc().field_71441_e.func_175625_s(ClientUtils.mc().field_71476_x.func_178782_a()) instanceof TileEntitySampleDrill) {
            chunkBorders = new int[] { (int)player.field_70165_t >> 4 << 4, (int)player.field_70161_v >> 4 << 4 };
        }
        final float partial = event.getPartialTicks();
        if (!ParticleFractal.PARTICLE_FRACTAL_DEQUE.isEmpty()) {
            final double px = TileEntityRendererDispatcher.field_147554_b;
            final double py = TileEntityRendererDispatcher.field_147555_c;
            final double pz = TileEntityRendererDispatcher.field_147552_d;
            final Tessellator tessellator = Tessellator.func_178181_a();
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            GlStateManager.func_179129_p();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179103_j(7425);
            tessellator.func_178180_c().func_178969_c(-px, -py, -pz);
            ParticleFractal part;
            while ((part = ParticleFractal.PARTICLE_FRACTAL_DEQUE.pollFirst()) != null) {
                part.render(tessellator, tessellator.func_178180_c(), partial);
            }
            tessellator.func_178180_c().func_178969_c(0.0, 0.0, 0.0);
            GlStateManager.func_179103_j(7424);
            GlStateManager.func_179089_o();
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
        }
        if (chunkBorders != null) {
            renderChunkBorders(player, chunkBorders[0], chunkBorders[1]);
        }
        if (!ClientEventHandler.FAILED_CONNECTIONS.isEmpty()) {
            Entity viewer = ClientUtils.mc().func_175606_aa();
            if (viewer == null) {
                viewer = (Entity)player;
            }
            final double dx = viewer.field_70142_S + (viewer.field_70165_t - viewer.field_70142_S) * partial;
            final double dy = viewer.field_70137_T + (viewer.field_70163_u - viewer.field_70137_T) * partial;
            final double dz = viewer.field_70136_U + (viewer.field_70161_v - viewer.field_70136_U) * partial;
            final Tessellator tes = Tessellator.func_178181_a();
            final BufferBuilder bb = tes.func_178180_c();
            final float oldLineWidth = GL11.glGetFloat(2849);
            GlStateManager.func_187441_d(5.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            bb.func_181668_a(1, DefaultVertexFormats.field_181706_f);
            for (final Map.Entry<ImmersiveNetHandler.Connection, Pair<BlockPos, AtomicInteger>> entry : ClientEventHandler.FAILED_CONNECTIONS.entrySet()) {
                final ImmersiveNetHandler.Connection conn = entry.getKey();
                bb.func_178969_c(conn.start.func_177958_n() - dx, conn.start.func_177956_o() - dy, conn.start.func_177952_p() - dz);
                final Vec3d[] points = conn.getSubVertices((World)ClientUtils.mc().field_71441_e);
                final int time = ((AtomicInteger)entry.getValue().getValue()).get();
                float alpha = (float)Math.min((2.0 + Math.sin(time * 3.141592653589793 / 40.0)) / 3.0, time / 20.0f);
                for (int i = 0; i < points.length - 1; ++i) {
                    bb.func_181662_b(points[i].field_72450_a, points[i].field_72448_b, points[i].field_72449_c).func_181666_a(1.0f, 0.0f, 0.0f, alpha).func_181675_d();
                    alpha = (float)Math.min((2.0 + Math.sin((time + (i + 1) * 8) * 3.141592653589793 / 40.0)) / 3.0, time / 20.0f);
                    bb.func_181662_b(points[i + 1].field_72450_a, points[i + 1].field_72448_b, points[i + 1].field_72449_c).func_181666_a(1.0f, 0.0f, 0.0f, alpha).func_181675_d();
                }
            }
            bb.func_178969_c(0.0, 0.0, 0.0);
            tes.func_78381_a();
            GlStateManager.func_187441_d(oldLineWidth);
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 0.5f);
            this.renderObstructingBlocks(bb, tes, dx, dy, dz);
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
        }
    }
    
    private static void renderChunkBorders(final EntityPlayer player, final int chunkX, final int chunkZ) {
        final double px = TileEntityRendererDispatcher.field_147554_b;
        final double py = TileEntityRendererDispatcher.field_147555_c;
        final double pz = TileEntityRendererDispatcher.field_147552_d;
        final int y = Math.min((int)player.field_70163_u, player.func_130014_f_().func_175726_f(new BlockPos(player.field_70165_t, 0.0, player.field_70161_v)).func_177442_v()) - 2;
        final float h = (float)Math.max(32.0, player.field_70163_u - y + 4.0);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        final float r = Lib.COLOUR_F_ImmersiveOrange[0];
        final float g = Lib.COLOUR_F_ImmersiveOrange[1];
        final float b = Lib.COLOUR_F_ImmersiveOrange[2];
        BufferBuilder.func_178969_c(chunkX - px, y + 2 - py, chunkZ - pz);
        GlStateManager.func_187441_d(5.0f);
        BufferBuilder.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        BufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, (double)h, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 0.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, (double)h, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 0.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, (double)h, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 0.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, (double)h, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(0.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 2.0, 0.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        BufferBuilder.func_181662_b(16.0, 2.0, 16.0).func_181666_a(r, g, b, 0.375f).func_181675_d();
        tessellator.func_78381_a();
        BufferBuilder.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179089_o();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }
    
    @SubscribeEvent
    public void onClientDeath(final LivingDeathEvent event) {
    }
    
    @SubscribeEvent
    public void onRenderLivingPre(final RenderLivingEvent.Pre event) {
        if (event.getEntity().getEntityData().func_74764_b("headshot")) {
            final ModelBase model = event.getRenderer().field_77045_g;
            if (model instanceof ModelBiped) {
                ((ModelBiped)model).field_78116_c.field_78806_j = false;
            }
            else if (model instanceof ModelVillager) {
                ((ModelVillager)model).field_78191_a.field_78806_j = false;
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderLivingPost(final RenderLivingEvent.Post event) {
        if (event.getEntity().getEntityData().func_74764_b("headshot")) {
            final ModelBase model = event.getRenderer().field_77045_g;
            if (model instanceof ModelBiped) {
                ((ModelBiped)model).field_78116_c.field_78806_j = true;
            }
            else if (model instanceof ModelVillager) {
                ((ModelVillager)model).field_78191_a.field_78806_j = true;
            }
        }
    }
    
    @SubscribeEvent
    public void onLoginClientPre(final FMLNetworkEvent.ClientConnectedToServerEvent ev) {
        this.justLoggedIn = true;
    }
    
    @SubscribeEvent
    public void onLoginClient(final EntityJoinWorldEvent ev) {
        if (ev.getEntity() == Minecraft.func_71410_x().field_71439_g && this.justLoggedIn) {
            final String javaV = System.getProperty("java.version");
            if (javaV.equals("1.8.0_25")) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.old_java", new Object[] { javaV }));
            }
            this.justLoggedIn = false;
        }
    }
    
    static {
        BULLET_TOOLTIP = new String[] { "  IE ", "  AMMO ", "  HERE ", "  -- " };
        ClientEventHandler.skyhookGrabableConnections = new HashSet<ImmersiveNetHandler.Connection>();
        FAILED_CONNECTIONS = new HashMap<ImmersiveNetHandler.Connection, Pair<BlockPos, AtomicInteger>>();
        ClientEventHandler.rotationArrowCoords = new double[][] { { 0.375, 0.0 }, { 0.5, -0.125 }, { 0.4375, -0.125 }, { 0.4375, -0.25 }, { 0.25, -0.4375 }, { -0.25, -0.4375 }, { -0.4375, -0.25 }, { -0.4375, -0.0625 }, { -0.3125, -0.0625 }, { -0.3125, -0.1875 }, { -0.1875, -0.3125 }, { 0.1875, -0.3125 }, { 0.3125, -0.1875 }, { 0.3125, -0.125 }, { 0.25, -0.125 } };
        ClientEventHandler.rotationArrowQuads = new double[][] { ClientEventHandler.rotationArrowCoords[7], ClientEventHandler.rotationArrowCoords[8], ClientEventHandler.rotationArrowCoords[6], ClientEventHandler.rotationArrowCoords[9], ClientEventHandler.rotationArrowCoords[5], ClientEventHandler.rotationArrowCoords[10], ClientEventHandler.rotationArrowCoords[4], ClientEventHandler.rotationArrowCoords[11], ClientEventHandler.rotationArrowCoords[3], ClientEventHandler.rotationArrowCoords[12], ClientEventHandler.rotationArrowCoords[2], ClientEventHandler.rotationArrowCoords[13], ClientEventHandler.rotationArrowCoords[1], ClientEventHandler.rotationArrowCoords[14], ClientEventHandler.rotationArrowCoords[0], ClientEventHandler.rotationArrowCoords[0] };
        ClientEventHandler.arrowCoords = new float[][] { { 0.0f, 0.375f }, { 0.3125f, 0.0625f }, { 0.125f, 0.0625f }, { 0.125f, -0.375f }, { -0.125f, -0.375f }, { -0.125f, 0.0625f }, { -0.3125f, 0.0625f } };
        ClientEventHandler.sampleDrill = ItemStack.field_190927_a;
        ClientEventHandler.coreSample = ItemStack.field_190927_a;
    }
}
