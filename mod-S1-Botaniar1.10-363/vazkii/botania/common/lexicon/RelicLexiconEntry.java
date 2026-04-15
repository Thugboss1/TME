// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.advancements.Advancement;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconCategory;
import net.minecraft.util.ResourceLocation;

public class RelicLexiconEntry extends BasicLexiconEntry
{
    private final ResourceLocation advancement;
    
    public RelicLexiconEntry(final String unlocalizedName, final LexiconCategory category, final ResourceLocation advancement) {
        super(unlocalizedName, category);
        this.setKnowledgeType(BotaniaAPI.relicKnowledge);
        this.advancement = advancement;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean isVisible() {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (this.advancement == null || player.field_71075_bZ.field_75098_d) {
            return true;
        }
        final Advancement adv = player.field_71174_a.func_191982_f().func_194229_a().func_192084_a(this.advancement);
        final AdvancementProgress progress = player.field_71174_a.func_191982_f().field_192803_d.get(adv);
        return progress != null && progress.func_192105_a();
    }
}
