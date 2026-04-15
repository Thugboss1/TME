// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import thaumcraft.api.golems.GolemHelper;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.util.ActionResult;
import thaumcraft.api.golems.seals.ISealEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.common.golems.seals.SealEntity;
import thaumcraft.common.golems.seals.SealHandler;
import thaumcraft.api.golems.seals.SealPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.golems.ISealDisplayer;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemSealCopier extends ItemTABase implements ISealDisplayer
{
    public ItemSealCopier() {
        super(new String[0]);
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("holding"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("seal", 10)) {
                    return 1.0f;
                }
                return 0.0f;
            }
        });
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (!world.field_72995_K) {
            final ItemStack held = player.func_184586_b(hand);
            final Vec3d eyes = player.func_174824_e(1.0f);
            final Vec3d dir = player.func_70040_Z();
            final Vec3d extended = eyes.func_72441_c(dir.field_72450_a * 10.0, dir.field_72448_b * 10.0, dir.field_72449_c * 10.0);
            final RayTraceResult result = world.func_147447_a(eyes, extended, false, false, true);
            final BlockPos p = result.func_178782_a();
            final ISealEntity seal = SealHandler.getSealEntity(world.field_73011_w.getDimension(), new SealPos(p, result.field_178784_b));
            if (seal != null) {
                if (held.func_77942_o() && held.func_77978_p().func_150297_b("seal", 10)) {
                    if (held.func_77978_p().func_74779_i("sealType").equals(seal.getSeal().getKey()) && (!seal.isLocked() || seal.getOwner().isEmpty() || seal.getOwner().equals(player.func_110124_au().toString()))) {
                        final SealPos oldPos = seal.getSealPos();
                        SealHandler.removeSealEntity(world, oldPos, true);
                        seal.readNBT(held.func_77978_p().func_74775_l("seal"));
                        seal.getSealPos().face = oldPos.face;
                        seal.getSealPos().pos = oldPos.pos;
                        SealHandler.addSealEntity(world, (SealEntity)seal);
                        world.func_184133_a((EntityPlayer)null, result.func_178782_a(), SoundsTC.scan, SoundCategory.PLAYERS, 0.75f, 0.95f);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.BLOCK_RUNES, new double[] { p.func_177958_n(), p.func_177956_o(), p.func_177952_p() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)p.func_177958_n(), (double)p.func_177956_o(), (double)p.func_177952_p(), 64.0));
                        return EnumActionResult.SUCCESS;
                    }
                }
                else if (!seal.isLocked() || seal.getOwner().isEmpty() || seal.getOwner().equals(player.func_110124_au().toString())) {
                    final NBTTagCompound newCompound = new NBTTagCompound();
                    newCompound.func_74782_a("seal", (NBTBase)seal.writeNBT());
                    newCompound.func_74778_a("sealType", seal.getSeal().getKey());
                    held.func_77982_d(newCompound);
                    world.func_184133_a((EntityPlayer)null, p, SoundsTC.scan, SoundCategory.PLAYERS, 0.75f, 1.0f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.BLOCK_RUNES, new double[] { p.func_177958_n(), p.func_177956_o(), p.func_177952_p() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)p.func_177958_n(), (double)p.func_177956_o(), (double)p.func_177952_p(), 64.0));
                    return EnumActionResult.SUCCESS;
                }
            }
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (player.func_70093_af()) {
            player.func_184586_b(hand).func_77982_d((NBTTagCompound)null);
            world.func_184133_a((EntityPlayer)null, player.func_180425_c().func_177984_a(), SoundsTC.hhoff, SoundCategory.PLAYERS, 0.75f, 0.75f);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_MAGICAL;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("sealType", 8)) {
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.stored_seal", new Object[] { new TextComponentTranslation(ItemsTC.seals.func_77667_c(GolemHelper.getSealStack(stack.func_77978_p().func_74779_i("sealType"))) + ".name", new Object[0]).func_150254_d() }).func_150254_d());
        }
    }
}
