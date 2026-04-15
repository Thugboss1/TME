// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import vazkii.botania.common.item.ItemTwigWand;
import vazkii.botania.common.block.tile.TileTerraPlate;
import java.awt.Color;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.EnumParticleTypes;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketBotaniaEffect implements IMessage
{
    private EffectType type;
    private double x;
    private double y;
    private double z;
    private int[] args;
    
    public PacketBotaniaEffect() {
    }
    
    public PacketBotaniaEffect(final EffectType type, final double x, final double y, final double z, final int... args) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.z = z;
        this.args = args;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.type = EffectType.values()[buf.readByte()];
        this.x = buf.readDouble();
        this.y = buf.readDouble();
        this.z = buf.readDouble();
        this.args = new int[this.type.argCount];
        for (int i = 0; i < this.args.length; ++i) {
            this.args[i] = ByteBufUtils.readVarInt(buf, 5);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.type.ordinal());
        buf.writeDouble(this.x);
        buf.writeDouble(this.y);
        buf.writeDouble(this.z);
        for (int i = 0; i < this.type.argCount; ++i) {
            ByteBufUtils.writeVarInt(buf, this.args[i], 5);
        }
    }
    
    public static class Handler implements IMessageHandler<PacketBotaniaEffect, IMessage>
    {
        public IMessage onMessage(final PacketBotaniaEffect message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
                @Override
                public void run() {
                    final Minecraft mc = Minecraft.func_71410_x();
                    final World world = (World)mc.field_71441_e;
                    switch (message.type) {
                        case PAINT_LENS: {
                            final EnumDyeColor placeColor = EnumDyeColor.func_176764_b(message.args[0]);
                            final int hex = placeColor.func_193350_e();
                            final int r = (hex & 0xFF0000) >> 16;
                            final int g = (hex & 0xFF00) >> 8;
                            final int b = hex & 0xFF;
                            for (int i = 0; i < 10; ++i) {
                                final BlockPos pos = new BlockPos(message.x, message.y, message.z).func_177972_a(EnumFacing.field_82609_l[world.field_73012_v.nextInt(6)]);
                                Botania.proxy.sparkleFX(pos.func_177958_n() + (float)Math.random(), pos.func_177956_o() + (float)Math.random(), pos.func_177952_p() + (float)Math.random(), r / 255.0f, g / 255.0f, b / 255.0f, 0.6f + (float)Math.random() * 0.5f, 5);
                            }
                            break;
                        }
                        case ARENA_INDICATOR: {
                            for (int j = 0; j < 360; j += 8) {
                                final float r2 = 1.0f;
                                final float g2 = 0.0f;
                                final float b2 = 1.0f;
                                final float rad = j * 3.1415927f / 180.0f;
                                final double x = message.x + 0.5 - Math.cos(rad) * 12.0;
                                final double y = message.y + 0.5;
                                final double z = message.z + 0.5 - Math.sin(rad) * 12.0;
                                Botania.proxy.sparkleFX(x, y, z, r2, g2, b2, 5.0f, 120);
                            }
                            break;
                        }
                        case ITEM_SMOKE: {
                            final Entity item = world.func_73045_a(message.args[0]);
                            if (item == null) {
                                return;
                            }
                            for (int p = message.args[1], k = 0; k < p; ++k) {
                                final double m = 0.01;
                                final double d0 = item.field_70170_p.field_73012_v.nextGaussian() * m;
                                final double d2 = item.field_70170_p.field_73012_v.nextGaussian() * m;
                                final double d3 = item.field_70170_p.field_73012_v.nextGaussian() * m;
                                final double d4 = 10.0;
                                item.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, message.x + item.field_70170_p.field_73012_v.nextFloat() * item.field_70130_N * 2.0f - item.field_70130_N - d0 * d4, message.y + item.field_70170_p.field_73012_v.nextFloat() * item.field_70131_O - d2 * d4, message.z + item.field_70170_p.field_73012_v.nextFloat() * item.field_70130_N * 2.0f - item.field_70130_N - d3 * d4, d0, d2, d3, new int[0]);
                            }
                            break;
                        }
                        case SPARK_NET_INDICATOR: {
                            final Entity e1 = world.func_73045_a(message.args[0]);
                            final Entity e2 = world.func_73045_a(message.args[1]);
                            if (e1 == null || e2 == null) {
                                return;
                            }
                            final Vector3 orig = new Vector3(e1.field_70165_t, e1.field_70163_u + 0.25, e1.field_70161_v);
                            final Vector3 end = new Vector3(e2.field_70165_t, e2.field_70163_u + 0.25, e2.field_70161_v);
                            final Vector3 diff = end.subtract(orig);
                            final Vector3 movement = diff.normalize().multiply(0.1);
                            final int iters = (int)(diff.mag() / movement.mag());
                            final float huePer = 1.0f / iters;
                            final float hueSum = (float)Math.random();
                            Vector3 currentPos = orig;
                            for (int l = 0; l < iters; ++l) {
                                final float hue = l * huePer + hueSum;
                                final Color color = Color.getHSBColor(hue, 1.0f, 1.0f);
                                final float r3 = Math.min(1.0f, color.getRed() / 255.0f + 0.4f);
                                final float g3 = Math.min(1.0f, color.getGreen() / 255.0f + 0.4f);
                                final float b3 = Math.min(1.0f, color.getBlue() / 255.0f + 0.4f);
                                Botania.proxy.setSparkleFXNoClip(true);
                                Botania.proxy.sparkleFX(currentPos.x, currentPos.y, currentPos.z, r3, g3, b3, 1.0f, 12);
                                Botania.proxy.setSparkleFXNoClip(false);
                                currentPos = currentPos.add(movement);
                            }
                            break;
                        }
                        case SPARK_MANA_FLOW: {
                            final Entity e1 = world.func_73045_a(message.args[0]);
                            final Entity e2 = world.func_73045_a(message.args[1]);
                            if (e1 == null || e2 == null) {
                                return;
                            }
                            final double rc = 0.45;
                            final Vector3 thisVec = Vector3.fromEntityCenter(e1).add((Math.random() - 0.5) * rc, (Math.random() - 0.5) * rc, (Math.random() - 0.5) * rc);
                            final Vector3 receiverVec = Vector3.fromEntityCenter(e2).add((Math.random() - 0.5) * rc, (Math.random() - 0.5) * rc, (Math.random() - 0.5) * rc);
                            final Vector3 motion = receiverVec.subtract(thisVec).multiply(0.03999999910593033);
                            final float r4 = 0.4f + 0.3f * (float)Math.random();
                            final float g4 = 0.4f + 0.3f * (float)Math.random();
                            final float b4 = 0.4f + 0.3f * (float)Math.random();
                            final float size = 0.125f + 0.125f * (float)Math.random();
                            Botania.proxy.wispFX(thisVec.x, thisVec.y, thisVec.z, r4, g4, b4, size, (float)motion.x, (float)motion.y, (float)motion.z);
                            break;
                        }
                        case ENCHANTER_DESTROY: {
                            for (int j = 0; j < 50; ++j) {
                                final float red = (float)Math.random();
                                final float green = (float)Math.random();
                                final float blue = (float)Math.random();
                                Botania.proxy.wispFX(message.x, message.y, message.z, red, green, blue, (float)Math.random() * 0.15f + 0.15f, (float)(Math.random() - 0.5) * 0.25f, (float)(Math.random() - 0.5) * 0.25f, (float)(Math.random() - 0.5) * 0.25f);
                            }
                            break;
                        }
                        case BLACK_LOTUS_DISSOLVE: {
                            for (int j = 0; j < 50; ++j) {
                                final float r2 = (float)Math.random() * 0.35f;
                                final float g2 = 0.0f;
                                final float b2 = (float)Math.random() * 0.35f;
                                final float s = 0.45f * (float)Math.random() * 0.25f;
                                final float m2 = 0.045f;
                                final float mx = ((float)Math.random() - 0.5f) * m2;
                                final float my = (float)Math.random() * m2;
                                final float mz = ((float)Math.random() - 0.5f) * m2;
                                Botania.proxy.wispFX(message.x, message.y, message.z, r2, g2, b2, s, mx, my, mz);
                            }
                            break;
                        }
                        case TERRA_PLATE: {
                            final TileEntity te = world.func_175625_s(new BlockPos(message.x, message.y, message.z));
                            if (te instanceof TileTerraPlate) {
                                final int ticks = (int)(100.0 * (((TileTerraPlate)te).getCurrentMana() / 500000.0));
                                final int totalSpiritCount = 3;
                                final double tickIncrement = 360.0 / totalSpiritCount;
                                final int speed = 5;
                                double wticks = ticks * speed - tickIncrement;
                                final double r5 = Math.sin((ticks - 100) / 10.0) * 2.0;
                                final double g5 = Math.sin(wticks * 3.141592653589793 / 180.0 * 0.55);
                                for (int i2 = 0; i2 < totalSpiritCount; ++i2) {
                                    final double x2 = message.x + Math.sin(wticks * 3.141592653589793 / 180.0) * r5 + 0.5;
                                    final double y2 = message.y + 0.25 + Math.abs(r5) * 0.7;
                                    final double z2 = message.z + Math.cos(wticks * 3.141592653589793 / 180.0) * r5 + 0.5;
                                    wticks += tickIncrement;
                                    final float[] colorsfx = { 0.0f, ticks / 100.0f, 1.0f - ticks / 100.0f };
                                    Botania.proxy.wispFX(x2, y2, z2, colorsfx[0], colorsfx[1], colorsfx[2], 0.85f, (float)g5 * 0.05f, 0.25f);
                                    Botania.proxy.wispFX(x2, y2, z2, colorsfx[0], colorsfx[1], colorsfx[2], (float)Math.random() * 0.1f + 0.1f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, 0.9f);
                                    if (ticks == 100) {
                                        for (int j2 = 0; j2 < 15; ++j2) {
                                            Botania.proxy.wispFX(message.x + 0.5, message.y + 0.5, message.z + 0.5, colorsfx[0], colorsfx[1], colorsfx[2], (float)Math.random() * 0.15f + 0.15f, (float)(Math.random() - 0.5) * 0.125f, (float)(Math.random() - 0.5) * 0.125f, (float)(Math.random() - 0.5) * 0.125f);
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        case FLUGEL_EFFECT: {
                            final Entity entity = world.func_73045_a(message.args[0]);
                            if (entity != null) {
                                for (int i3 = 0; i3 < 15; ++i3) {
                                    final float x3 = (float)(entity.field_70165_t + Math.random());
                                    final float y3 = (float)(entity.field_70163_u + Math.random());
                                    final float z3 = (float)(entity.field_70161_v + Math.random());
                                    Botania.proxy.wispFX(x3, y3, z3, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random(), -0.3f + (float)Math.random() * 0.2f);
                                }
                                break;
                            }
                            break;
                        }
                        case PARTICLE_BEAM: {
                            ItemTwigWand.doParticleBeam((World)Minecraft.func_71410_x().field_71441_e, new Vector3(message.x, message.y, message.z), new Vector3(message.args[0] + 0.5, message.args[1] + 0.5, message.args[2] + 0.5));
                            break;
                        }
                        case DIVA_EFFECT: {
                            final Entity target = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.args[0]);
                            if (target == null) {
                                break;
                            }
                            final double x4 = target.field_70165_t;
                            final double y4 = target.field_70163_u;
                            final double z4 = target.field_70161_v;
                            for (int i4 = 0; i4 < 50; ++i4) {
                                Botania.proxy.sparkleFX(x4 + Math.random() * target.field_70130_N, y4 + Math.random() * target.field_70131_O, z4 + Math.random() * target.field_70130_N, 1.0f, 1.0f, 0.25f, 1.0f, 3);
                            }
                            break;
                        }
                    }
                }
            });
            return null;
        }
    }
    
    public enum EffectType
    {
        PAINT_LENS(1), 
        ARENA_INDICATOR(0), 
        ITEM_SMOKE(2), 
        SPARK_NET_INDICATOR(2), 
        SPARK_MANA_FLOW(2), 
        ENCHANTER_DESTROY(0), 
        BLACK_LOTUS_DISSOLVE(0), 
        TERRA_PLATE(0), 
        FLUGEL_EFFECT(1), 
        PARTICLE_BEAM(3), 
        DIVA_EFFECT(1);
        
        private final int argCount;
        
        private EffectType(final int argCount) {
            this.argCount = argCount;
        }
    }
}
