// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.compat;

import forestry.mail.blocks.BlockRegistryMail;
import forestry.core.utils.JeiUtil;
import net.minecraft.block.Block;
import forestry.mail.ModuleMail;
import forestry.modules.ModuleHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class MailJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("mail")) {
            return;
        }
        final BlockRegistryMail blocks = ModuleMail.getBlocks();
        JeiUtil.addDescription(registry, blocks.mailbox, blocks.stampCollector, blocks.tradeStation);
    }
}
