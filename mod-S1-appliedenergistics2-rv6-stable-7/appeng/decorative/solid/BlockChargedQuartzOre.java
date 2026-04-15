// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.ChargedOreFX;
import appeng.core.AppEng;
import appeng.core.AEConfig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import appeng.api.exceptions.MissingDefinitionException;
import appeng.api.AEApi;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;

public class BlockChargedQuartzOre extends BlockQuartzOre
{
    @Override
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return AEApi.instance().definitions().materials().certusQuartzCrystalCharged().maybeItem().orElseThrow(() -> new MissingDefinitionException("Tried to access charged certus quartz crystal, even though they are disabled"));
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return AEApi.instance().definitions().materials().certusQuartzCrystalCharged().maybeStack(1).orElseThrow(() -> new MissingDefinitionException("Tried to access charged certus quartz crystal, even though they are disabled")).func_77952_i();
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return AEApi.instance().definitions().blocks().quartzOreCharged().maybeStack(1).orElseThrow(() -> new MissingDefinitionException("Tried to access charged certus quartz ore, even though they are disabled"));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        double xOff = r.nextFloat();
        double yOff = r.nextFloat();
        double zOff = r.nextFloat();
        switch (r.nextInt(6)) {
            case 0: {
                xOff = -0.01;
                break;
            }
            case 1: {
                yOff = -0.01;
                break;
            }
            case 2: {
                xOff = -0.01;
                break;
            }
            case 3: {
                zOff = -0.01;
                break;
            }
            case 4: {
                xOff = 1.01;
                break;
            }
            case 5: {
                yOff = 1.01;
                break;
            }
            case 6: {
                zOff = 1.01;
                break;
            }
        }
        if (AppEng.proxy.shouldAddParticles(r)) {
            final ChargedOreFX fx = new ChargedOreFX(w, pos.func_177958_n() + xOff, pos.func_177956_o() + yOff, pos.func_177952_p() + zOff, 0.0f, 0.0f, 0.0f);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
        }
    }
}
