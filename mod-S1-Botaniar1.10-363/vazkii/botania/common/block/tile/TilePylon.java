// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.api.state.enums.AlfPortalState;
import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.common.Botania;
import java.util.Random;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.state.enums.PylonVariant;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TilePylon extends TileEntity implements ITickable
{
    boolean activated;
    BlockPos centerPos;
    int ticks;
    
    public TilePylon() {
        this.activated = false;
        this.ticks = 0;
    }
    
    public void func_73660_a() {
        ++this.ticks;
        if (this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c() != ModBlocks.pylon) {
            return;
        }
        final PylonVariant variant = (PylonVariant)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT);
        if (this.activated && this.field_145850_b.field_72995_K) {
            if (this.field_145850_b.func_180495_p(this.centerPos).func_177230_c() != this.getBlockForMeta() || (variant == PylonVariant.NATURA && (this.portalOff() || this.field_145850_b.func_180495_p(this.func_174877_v().func_177977_b()).func_177230_c() != ModBlocks.pool))) {
                this.activated = false;
                return;
            }
            Vector3 centerBlock = new Vector3(this.centerPos.func_177958_n() + 0.5, this.centerPos.func_177956_o() + 0.75 + (Math.random() - 0.125), this.centerPos.func_177952_p() + 0.5);
            if (variant == PylonVariant.NATURA) {
                if (ConfigHandler.elfPortalParticlesEnabled) {
                    double worldTime = this.ticks;
                    worldTime += new Random(this.field_174879_c.hashCode()).nextInt(1000);
                    worldTime /= 5.0;
                    final float r = 0.75f + (float)Math.random() * 0.05f;
                    final double x = this.field_174879_c.func_177958_n() + 0.5 + Math.cos(worldTime) * r;
                    final double z = this.field_174879_c.func_177952_p() + 0.5 + Math.sin(worldTime) * r;
                    final Vector3 ourCoords = new Vector3(x, this.field_174879_c.func_177956_o() + 0.25, z);
                    centerBlock = centerBlock.subtract(new Vector3(0.0, 0.5, 0.0));
                    final Vector3 movementVector = centerBlock.subtract(ourCoords).normalize().multiply(0.2);
                    Botania.proxy.wispFX(x, this.field_174879_c.func_177956_o() + 0.25, z, (float)Math.random() * 0.25f, 0.75f + (float)Math.random() * 0.25f, (float)Math.random() * 0.25f, 0.25f + (float)Math.random() * 0.1f, -0.075f - (float)Math.random() * 0.015f);
                    if (this.field_145850_b.field_73012_v.nextInt(3) == 0) {
                        Botania.proxy.wispFX(x, this.field_174879_c.func_177956_o() + 0.25, z, (float)Math.random() * 0.25f, 0.75f + (float)Math.random() * 0.25f, (float)Math.random() * 0.25f, 0.25f + (float)Math.random() * 0.1f, (float)movementVector.x, (float)movementVector.y, (float)movementVector.z);
                    }
                }
            }
            else {
                final Vector3 ourCoords2 = Vector3.fromTileEntityCenter(this).add(0.0, 1.0 + (Math.random() - 0.125), 0.0);
                final Vector3 movementVector2 = centerBlock.subtract(ourCoords2).normalize().multiply(0.2);
                final Block block = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c();
                if (block == ModBlocks.flower || block == ModBlocks.shinyFlower) {
                    final int hex = ((EnumDyeColor)this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177229_b((IProperty)BotaniaStateProps.COLOR)).field_193351_w;
                    final int r2 = (hex & 0xFF0000) >> 16;
                    final int g = (hex & 0xFF00) >> 8;
                    final int b = hex & 0xFF;
                    if (this.field_145850_b.field_73012_v.nextInt(4) == 0) {
                        Botania.proxy.sparkleFX(centerBlock.x + (Math.random() - 0.5) * 0.5, centerBlock.y, centerBlock.z + (Math.random() - 0.5) * 0.5, r2 / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random(), 8);
                    }
                    Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.5 + (Math.random() - 0.5) * 0.25, this.field_174879_c.func_177956_o() - 0.5, this.field_174879_c.func_177952_p() + 0.5 + (Math.random() - 0.5) * 0.25, r2 / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random() / 3.0f, -0.04f);
                    Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.5 + (Math.random() - 0.5) * 0.125, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5 + (Math.random() - 0.5) * 0.125, r2 / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random() / 5.0f, -0.001f);
                    Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.5 + (Math.random() - 0.5) * 0.25, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5 + (Math.random() - 0.5) * 0.25, r2 / 255.0f, g / 255.0f, b / 255.0f, (float)Math.random() / 8.0f, (float)movementVector2.x, (float)movementVector2.y, (float)movementVector2.z);
                }
            }
        }
        if (this.field_145850_b.field_73012_v.nextBoolean() && this.field_145850_b.field_72995_K) {
            Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + Math.random(), this.field_174879_c.func_177956_o() + Math.random() * 1.5, this.field_174879_c.func_177952_p() + Math.random(), (variant == PylonVariant.GAIA) ? 1.0f : 0.5f, (variant == PylonVariant.NATURA) ? 1.0f : 0.5f, (variant == PylonVariant.NATURA) ? 0.5f : 1.0f, (float)Math.random(), 2);
        }
    }
    
    private Block getBlockForMeta() {
        return (this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT) == PylonVariant.MANA) ? ModBlocks.enchanter : ModBlocks.alfPortal;
    }
    
    private boolean portalOff() {
        return this.field_145850_b.func_180495_p(this.centerPos).func_177230_c() != ModBlocks.alfPortal || this.field_145850_b.func_180495_p(this.centerPos).func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE) == AlfPortalState.OFF;
    }
}
