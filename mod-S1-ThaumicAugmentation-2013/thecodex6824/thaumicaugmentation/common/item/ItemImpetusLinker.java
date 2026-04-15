// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.item.IImpetusLinker;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProvider;
import thecodex6824.thaumicaugmentation.api.item.CapabilityImpetusLinker;
import thecodex6824.thaumicaugmentation.api.item.ImpetusLinker;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemImpetusLinker extends ItemTABase
{
    public ItemImpetusLinker() {
        super(new String[0]);
        this.func_77627_a(true);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final SimpleCapabilityProvider<IImpetusLinker> provider = new SimpleCapabilityProvider<IImpetusLinker>(new ImpetusLinker(), CapabilityImpetusLinker.IMPETUS_LINKER);
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (player != null && hand != null) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && tile.hasCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null)) {
                return NodeHelper.handleLinkInteract(tile, world, player.func_184586_b(hand), player, pos, side, hand) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
            }
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)((ImpetusLinker)stack.getCapability((Capability)CapabilityImpetusLinker.IMPETUS_LINKER, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((ImpetusLinker)stack.getCapability((Capability)CapabilityImpetusLinker.IMPETUS_LINKER, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
            }
            if (nbt.func_150297_b("item", 10)) {
                stack.func_77982_d(nbt.func_74775_l("item"));
            }
            else if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                nbt.func_82580_o("cap");
                if (!nbt.func_82582_d()) {
                    stack.func_77982_d(nbt);
                }
            }
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)nbt.func_74775_l("cap"));
            }
        }
    }
}
