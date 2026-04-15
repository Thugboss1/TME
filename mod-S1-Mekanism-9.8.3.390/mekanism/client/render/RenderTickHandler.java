// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.client.particle.Particle;
import mekanism.client.render.particle.EntityScubaBubbleFX;
import mekanism.client.render.particle.EntityJetpackSmokeFX;
import mekanism.client.render.particle.EntityJetpackFlameFX;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.client.gui.FontRenderer;
import mekanism.common.item.ItemFlamethrower;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import mekanism.api.Pos3D;
import java.util.UUID;
import mekanism.common.Mekanism;
import mekanism.api.EnumColor;
import mekanism.common.item.ItemScubaTank;
import mekanism.common.item.ItemJetpack;
import mekanism.common.config.MekanismConfig;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.client.ClientTickHandler;
import mekanism.common.ColourRGBA;
import net.minecraft.client.gui.ScaledResolution;
import mekanism.common.item.ItemConfigurator;
import mekanism.common.util.MekanismUtils;
import mekanism.api.MekanismAPI;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.Minecraft;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderTickHandler
{
    public static int modeSwitchTimer;
    public Random rand;
    public Minecraft mc;
    
    public RenderTickHandler() {
        this.rand = new Random();
        this.mc = Minecraft.func_71410_x();
    }
    
    @SubscribeEvent
    public void tickEnd(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END && this.mc.field_71439_g != null && this.mc.field_71441_e != null && !this.mc.func_147113_T()) {
            final FontRenderer font = this.mc.field_71466_p;
            if (font == null) {
                return;
            }
            final EntityPlayer player = (EntityPlayer)this.mc.field_71439_g;
            final World world = this.mc.field_71439_g.field_70170_p;
            final RayTraceResult pos = player.func_174822_a(40.0, 1.0f);
            if (pos != null) {
                final Coord4D obj = new Coord4D(pos.func_178782_a(), world);
                final Block block = obj.getBlock((IBlockAccess)world);
                if (block != null && MekanismAPI.debug && this.mc.field_71462_r == null && !this.mc.field_71474_y.field_74330_P) {
                    String tileDisplay = "";
                    if (obj.getTileEntity((IBlockAccess)world) != null && obj.getTileEntity((IBlockAccess)world).getClass() != null) {
                        tileDisplay = obj.getTileEntity((IBlockAccess)world).getClass().getSimpleName();
                    }
                    font.func_175063_a("Block: " + block.func_149739_a(), 1.0f, 1.0f, 4210752);
                    font.func_175063_a("Metadata: " + obj.getBlockState((IBlockAccess)world), 1.0f, 10.0f, 4210752);
                    font.func_175063_a("Location: " + MekanismUtils.getCoordDisplay(obj), 1.0f, 19.0f, 4210752);
                    font.func_175063_a("TileEntity: " + tileDisplay, 1.0f, 28.0f, 4210752);
                    font.func_175063_a("Side: " + pos.field_178784_b, 1.0f, 37.0f, 4210752);
                }
            }
            if (RenderTickHandler.modeSwitchTimer > 1 && this.mc.field_71462_r == null && player.func_184614_ca().func_77973_b() instanceof ItemConfigurator) {
                final ItemStack stack = player.func_184614_ca();
                final ScaledResolution scaledresolution = new ScaledResolution(this.mc);
                final ItemConfigurator.ConfiguratorMode mode = ((ItemConfigurator)stack.func_77973_b()).getState(stack);
                final int x = scaledresolution.func_78326_a();
                final int y = scaledresolution.func_78328_b();
                final int stringWidth = font.func_78256_a(mode.getName());
                final int color = new ColourRGBA(1.0, 1.0, 1.0, RenderTickHandler.modeSwitchTimer / 100.0f).argb();
                font.func_78276_b(mode.getColor() + mode.getName(), x / 2 - stringWidth / 2, y - 60, color);
            }
            RenderTickHandler.modeSwitchTimer = Math.max(RenderTickHandler.modeSwitchTimer - 1, 0);
            if (RenderTickHandler.modeSwitchTimer == 0) {
                ClientTickHandler.wheelStatus = 0;
            }
            if (this.mc.field_71462_r == null && !this.mc.field_71474_y.field_74319_N && !player.func_175149_v() && !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b()) {
                final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final ScaledResolution scaledresolution = new ScaledResolution(this.mc);
                final int y2 = scaledresolution.func_78328_b();
                final boolean alignLeft = MekanismConfig.current().client.alignHUDLeft.val();
                if (stack.func_77973_b() instanceof ItemJetpack) {
                    final ItemJetpack jetpack = (ItemJetpack)stack.func_77973_b();
                    this.drawString(scaledresolution, "Mode: " + jetpack.getMode(stack).getName(), alignLeft, y2 - 20, 13158600);
                    this.drawString(scaledresolution, "Hydrogen: " + jetpack.getStored(stack), alignLeft, y2 - 11, 13158600);
                }
                else if (stack.func_77973_b() instanceof ItemScubaTank) {
                    final ItemScubaTank scubaTank = (ItemScubaTank)stack.func_77973_b();
                    final String state = scubaTank.getFlowing(stack) ? (EnumColor.DARK_GREEN + "On") : (EnumColor.DARK_RED + "Off");
                    this.drawString(scaledresolution, "Mode: " + state, alignLeft, y2 - 20, 13158600);
                    this.drawString(scaledresolution, "Oxygen: " + scubaTank.getStored(stack), alignLeft, y2 - 11, 13158600);
                }
            }
            for (final UUID uuid : Mekanism.playerState.getActiveJetpacks()) {
                final EntityPlayer p = this.mc.field_71441_e.func_152378_a(uuid);
                if (p == null) {
                    continue;
                }
                final Pos3D playerPos = new Pos3D((Entity)p).translate(0.0, 1.7, 0.0);
                final float random = (this.rand.nextFloat() - 0.5f) * 0.1f;
                final Pos3D vLeft = new Pos3D(-0.43, -0.55, -0.54).rotatePitch(p.func_70093_af() ? 20.0f : 0.0f).rotateYaw(p.field_70761_aq);
                final Pos3D vRight = new Pos3D(0.43, -0.55, -0.54).rotatePitch(p.func_70093_af() ? 20.0f : 0.0f).rotateYaw(p.field_70761_aq);
                final Pos3D vCenter = new Pos3D((this.rand.nextFloat() - 0.5f) * 0.4f, -0.86, -0.3).rotatePitch(p.func_70093_af() ? 25.0f : 0.0f).rotateYaw(p.field_70761_aq);
                final Pos3D rLeft = vLeft.scale(random);
                final Pos3D rRight = vRight.scale(random);
                Pos3D mLeft = vLeft.scale(0.2).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                Pos3D mRight = vRight.scale(0.2).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                final Pos3D mCenter = vCenter.scale(0.2).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                mLeft = mLeft.translate(rLeft);
                mRight = mRight.translate(rRight);
                Pos3D v = playerPos.translate(vLeft).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                this.spawnAndSetParticle(EnumParticleTypes.FLAME, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mLeft.field_72450_a, mLeft.field_72448_b, mLeft.field_72449_c);
                this.spawnAndSetParticle(EnumParticleTypes.SMOKE_NORMAL, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mLeft.field_72450_a, mLeft.field_72448_b, mLeft.field_72449_c);
                v = playerPos.translate(vRight).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                this.spawnAndSetParticle(EnumParticleTypes.FLAME, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mRight.field_72450_a, mRight.field_72448_b, mRight.field_72449_c);
                this.spawnAndSetParticle(EnumParticleTypes.SMOKE_NORMAL, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mRight.field_72450_a, mRight.field_72448_b, mRight.field_72449_c);
                v = playerPos.translate(vCenter).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                this.spawnAndSetParticle(EnumParticleTypes.FLAME, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mCenter.field_72450_a, mCenter.field_72448_b, mCenter.field_72449_c);
                this.spawnAndSetParticle(EnumParticleTypes.SMOKE_NORMAL, world, v.field_72450_a, v.field_72448_b, v.field_72449_c, mCenter.field_72450_a, mCenter.field_72448_b, mCenter.field_72449_c);
            }
            if (world.func_72820_D() % 4L == 0L) {
                for (final UUID uuid : Mekanism.playerState.getActiveGasmasks()) {
                    final EntityPlayer p = this.mc.field_71441_e.func_152378_a(uuid);
                    if (p != null) {
                        if (!p.func_70090_H()) {
                            continue;
                        }
                        final Pos3D playerPos = new Pos3D((Entity)p).translate(0.0, 1.7, 0.0);
                        final float xRand = (this.rand.nextFloat() - 0.5f) * 0.08f;
                        final float yRand = (this.rand.nextFloat() - 0.5f) * 0.05f;
                        final Pos3D vec = new Pos3D(0.4, 0.4, 0.4).multiply(new Pos3D(p.func_70676_i(1.0f))).translate(0.0, -0.2, 0.0);
                        final Pos3D motion = vec.scale(0.2).translate(new Pos3D(p.field_70159_w, p.field_70181_x, p.field_70179_y));
                        final Pos3D v2 = playerPos.translate(vec);
                        this.spawnAndSetParticle(EnumParticleTypes.WATER_BUBBLE, world, v2.field_72450_a, v2.field_72448_b, v2.field_72449_c, motion.field_72450_a, motion.field_72448_b + 0.2, motion.field_72449_c);
                    }
                }
            }
            if (world.func_72820_D() % 4L == 0L) {
                for (final EntityPlayer p2 : world.field_73010_i) {
                    if (!Mekanism.playerState.isFlamethrowerOn(p2) && !p2.field_82175_bq) {
                        final ItemStack currentItem = p2.field_71071_by.func_70448_g();
                        if (currentItem.func_190926_b() || !(currentItem.func_77973_b() instanceof ItemFlamethrower) || ((ItemFlamethrower)currentItem.func_77973_b()).getGas(currentItem) == null) {
                            continue;
                        }
                        final Pos3D playerPos = new Pos3D((Entity)p2);
                        double flameXCoord = 0.0;
                        double flameYCoord = 1.5;
                        double flameZCoord = 0.0;
                        final Pos3D flameMotion = new Pos3D(p2.field_70159_w, p2.field_70122_E ? 0.0 : p2.field_70181_x, p2.field_70179_y);
                        Pos3D flameVec;
                        if (player == p2 && this.mc.field_71474_y.field_74320_O == 0) {
                            flameVec = new Pos3D(1.0, 1.0, 1.0).multiply(p2.func_70676_i(1.0f)).rotateYaw(5.0f).translate(flameXCoord, flameYCoord + 0.1, flameZCoord);
                        }
                        else {
                            flameXCoord += 0.25;
                            flameXCoord -= 0.44999998807907104;
                            flameZCoord += 0.15000000596046448;
                            if (p2.func_70093_af()) {
                                flameYCoord -= 0.550000011920929;
                                flameZCoord -= 0.15000000596046448;
                            }
                            if (player == p2) {
                                flameYCoord -= 0.5;
                            }
                            else {
                                flameYCoord -= 0.5;
                            }
                            flameZCoord += 1.0499999523162842;
                            flameVec = new Pos3D(flameXCoord, flameYCoord, flameZCoord).rotateYaw(p2.field_70761_aq);
                        }
                        final Pos3D mergedVec = playerPos.translate(flameVec);
                        this.spawnAndSetParticle(EnumParticleTypes.FLAME, world, mergedVec.field_72450_a, mergedVec.field_72448_b, mergedVec.field_72449_c, flameMotion.field_72450_a, flameMotion.field_72448_b, flameMotion.field_72449_c);
                    }
                }
            }
        }
    }
    
    public void spawnAndSetParticle(final EnumParticleTypes s, final World world, final double x, final double y, final double z, final double velX, final double velY, final double velZ) {
        Particle fx = null;
        if (s.equals((Object)EnumParticleTypes.FLAME)) {
            fx = (Particle)new EntityJetpackFlameFX(world, x, y, z, velX, velY, velZ);
        }
        else if (s.equals((Object)EnumParticleTypes.SMOKE_NORMAL)) {
            fx = (Particle)new EntityJetpackSmokeFX(world, x, y, z, velX, velY, velZ);
        }
        else if (s.equals((Object)EnumParticleTypes.WATER_BUBBLE)) {
            fx = (Particle)new EntityScubaBubbleFX(world, x, y, z, velX, velY, velZ);
        }
        this.mc.field_71452_i.func_78873_a(fx);
    }
    
    private void drawString(final ScaledResolution res, final String s, final boolean leftSide, final int y, final int color) {
        final FontRenderer font = this.mc.field_71466_p;
        if (leftSide) {
            font.func_175063_a(s, 2.0f, (float)y, color);
        }
        else {
            final int width = font.func_78256_a(s) + 2;
            font.func_175063_a(s, (float)(res.func_78326_a() - width), (float)y, color);
        }
    }
    
    static {
        RenderTickHandler.modeSwitchTimer = 0;
    }
}
