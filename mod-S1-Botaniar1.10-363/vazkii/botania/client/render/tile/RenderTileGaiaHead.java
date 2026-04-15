// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.EnumFacing;
import vazkii.botania.client.render.entity.RenderDoppleganger;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;

public class RenderTileGaiaHead extends TileEntitySkullRenderer
{
    public void func_192841_a(final TileEntitySkull skull, final double x, final double y, final double z, final float partialTicks, final int digProgress, final float unused) {
        ShaderHelper.useShader(ShaderHelper.doppleganger, RenderDoppleganger.defaultCallback);
        this.func_188190_a((float)x, (float)y, (float)z, (skull == null) ? EnumFacing.NORTH : EnumFacing.func_82600_a(skull.func_145832_p() & 0x7), (skull == null) ? 0.0f : (skull.func_145906_b() * 360 / 16.0f), 3, null, digProgress, partialTicks);
        ShaderHelper.releaseShader();
    }
    
    public void func_147497_a(@Nonnull final TileEntityRendererDispatcher dispatcher) {
        this.field_147501_a = dispatcher;
    }
    
    public void func_188190_a(final float x, final float y, final float z, @Nonnull final EnumFacing facing, final float rotation, int skullType, @Nullable GameProfile profile, final int destroyStage, final float animateTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Entity view = mc.func_175606_aa();
        profile = null;
        if (view instanceof EntityPlayer) {
            skullType = 3;
            profile = ((EntityPlayer)mc.func_175606_aa()).func_146103_bH();
        }
        else if (view instanceof EntitySkeleton) {
            skullType = 0;
        }
        else if (view instanceof EntityWitherSkeleton) {
            skullType = 1;
        }
        else if (view instanceof EntityWither) {
            skullType = 1;
        }
        else if (view instanceof EntityZombie) {
            skullType = 2;
        }
        else if (view instanceof EntityCreeper) {
            skullType = 4;
        }
        else if (view instanceof EntityDragon) {
            skullType = 5;
        }
        super.func_188190_a(x, y, z, facing, rotation, skullType, profile, destroyStage, animateTicks);
    }
}
