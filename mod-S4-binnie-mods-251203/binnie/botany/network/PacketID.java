// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import binnie.botany.api.genetics.EnumFlowerColor;
import forestry.api.genetics.AlleleManager;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.core.util.I18N;
import binnie.core.BinnieCore;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.network.packet.MessageNBT;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import binnie.core.network.packet.MessageBinnie;
import binnie.core.network.IPacketID;

public enum PacketID implements IPacketID
{
    FIELDKIT;
    
    @Override
    public void onMessage(final MessageBinnie message, final MessageContext context) {
        if (this == PacketID.FIELDKIT && context.side == Side.CLIENT) {
            final MessageNBT packet = new MessageNBT(message);
            this.onUseFieldKit(packet.getTagCompound());
        }
    }
    
    public void onUseFieldKit(final NBTTagCompound data) {
        final EntityPlayer player = BinnieCore.getBinnieProxy().getPlayer();
        String info = "";
        if (data.func_82582_d()) {
            info += I18N.localise("botany.flowers.species.not.discover");
        }
        else {
            final IAlleleFlowerSpecies primary = (IAlleleFlowerSpecies)AlleleManager.alleleRegistry.getAllele(data.func_74779_i("Species"));
            final IAlleleFlowerSpecies secondary = (IAlleleFlowerSpecies)AlleleManager.alleleRegistry.getAllele(data.func_74779_i("Species2"));
            final float age = data.func_74760_g("Age");
            final EnumFlowerColor color1 = EnumFlowerColor.get(data.func_74765_d("Colour"));
            final EnumFlowerColor color2 = EnumFlowerColor.get(data.func_74765_d("Colour2"));
            if (primary == null || secondary == null) {
                return;
            }
            info += I18N.localise("botany.flowers.fielkit.a");
            if (age == 0.0f) {
                info += "";
            }
            else if (age < 0.25f) {
                info = info + ' ' + I18N.localise("botany.flowers.fielkit.young");
            }
            else if (age < 0.75f) {
                info = info + ' ' + I18N.localise("botany.flowers.fielkit.mature");
            }
            else {
                info = info + ' ' + I18N.localise("botany.flowers.fielkit.old");
            }
            if (color1 == color2) {
                info = info + ' ' + color1.func_176610_l();
            }
            else {
                info = info + ' ' + color1.func_176610_l() + " & " + color2.func_176610_l();
            }
            if (primary == secondary) {
                info = info + ' ' + primary.getAlleleName();
            }
            else {
                info = info + ' ' + primary.getAlleleName() + '-' + secondary.getAlleleName() + ' ' + I18N.localise("botany.flowers.species.hybrid");
            }
            if (age == 0.0f) {
                info = info + ' ' + I18N.localise("botany.flowers.species.germling");
            }
            if (data.func_74767_n("Wilting")) {
                info = info + ". " + I18N.localise("botany.flowers.species.wilting");
            }
        }
        player.func_146105_b((ITextComponent)new TextComponentString(info), false);
    }
}
