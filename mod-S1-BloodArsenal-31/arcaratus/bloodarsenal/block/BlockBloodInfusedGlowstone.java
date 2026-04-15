// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import WayofTime.bloodmagic.altar.ComponentType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.block.SoundType;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.altar.IAltarComponent;
import net.minecraft.block.Block;

public class BlockBloodInfusedGlowstone extends Block implements IAltarComponent, IVariantProvider, IBABlock
{
    public BlockBloodInfusedGlowstone(final String name) {
        super(Material.field_151592_s);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(0.75f);
        this.func_149752_b(1.0f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149715_a(1.0f);
    }
    
    public int func_149679_a(final int fortune, final Random random) {
        return MathHelper.func_76125_a(this.func_149745_a(random) + random.nextInt(fortune + 1), 1, 4);
    }
    
    public int func_149745_a(final Random random) {
        return 2 + random.nextInt(3);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack().func_77973_b();
    }
    
    public ComponentType getType(final World world, final IBlockState state, final BlockPos pos) {
        return ComponentType.GLOWSTONE;
    }
}
