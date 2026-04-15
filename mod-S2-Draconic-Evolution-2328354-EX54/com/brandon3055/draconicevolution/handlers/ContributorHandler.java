// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import java.util.Locale;
import java.util.UUID;
import com.google.common.base.Charsets;
import java.util.LinkedHashMap;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import java.io.File;
import com.brandon3055.brandonscore.handlers.FileHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketContributor;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.client.ProcessHandlerClient;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.brandonscore.handlers.IProcess;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;

public class ContributorHandler
{
    public static Map<String, Contributor> contributors;
    public static boolean successfulLoad;
    private static DLThread thread;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new ContributorHandler());
        (ContributorHandler.thread = new DLThread()).start();
        final Contributor icicle = new Contributor();
        icicle.name = "TheIcicle";
        icicle.ign = "TheIcicle";
        icicle.setContribution("patreon");
        icicle.setDetails("");
        icicle.setContributionLevel(1);
        ContributorHandler.contributors.put(icicle.ign, icicle);
        final IProcess process = (IProcess)new IProcess() {
            public void updateProcess() {
                if (ContributorHandler.thread.isFinished()) {
                    ContributorHandler.thread = null;
                    readFile();
                    ContributorHandler.successfulLoad = true;
                    ContributorHandler.loadContributorConfig();
                    LogHelper.dev((Object)"Read Contributors File");
                }
                else if (ContributorHandler.thread.isFailed()) {
                    ContributorHandler.thread = null;
                    LogHelper.dev((Object)"Contributors File Download Failed");
                }
            }
            
            public boolean isDead() {
                return ContributorHandler.thread == null;
            }
        };
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            ProcessHandlerClient.addProcess(process);
        }
        else {
            ProcessHandler.addProcess(process);
        }
    }
    
    public static boolean isPlayerContributor(final EntityPlayer player) {
        return ContributorHandler.contributors.containsKey(player.func_70005_c_()) && ContributorHandler.contributors.get(player.func_70005_c_()).isUserValid(player);
    }
    
    @SubscribeEvent
    public void onPlayerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            for (final String contribName : ContributorHandler.contributors.keySet()) {
                for (final String name : FMLCommonHandler.instance().getMinecraftServerInstance().func_71213_z()) {
                    if (name.equals(contribName)) {
                        final Contributor contributor = ContributorHandler.contributors.get(contribName);
                        DraconicEvolution.network.sendTo((IMessage)new PacketContributor(contribName, contributor.contributorWingsEnabled, contributor.patreonBadgeEnabled, contributor.lolnetBadgeEnabled), (EntityPlayerMP)event.player);
                    }
                }
            }
        }
    }
    
    private static void readFile() {
        final File cFile = new File(FileHandler.brandon3055Folder, "contributors.json");
        if (!cFile.exists()) {
            LogHelper.error((Object)"Could not find contributors file");
            return;
        }
        try {
            final JsonReader reader = new JsonReader((Reader)new FileReader(cFile));
            reader.setLenient(true);
            reader.beginArray();
            while (reader.hasNext()) {
                reader.beginObject();
                final Contributor contributor = new Contributor();
                while (reader.hasNext()) {
                    final String name = reader.nextName();
                    if (name.equals("name")) {
                        contributor.name = reader.nextString();
                    }
                    else if (name.equals("ign")) {
                        contributor.ign = reader.nextString();
                    }
                    else if (name.equals("contribution")) {
                        contributor.setContribution(reader.nextString());
                    }
                    else if (name.equals("details")) {
                        contributor.setDetails(reader.nextString());
                    }
                    else if (name.equals("website")) {
                        contributor.website = reader.nextString();
                    }
                    else {
                        if (!name.equals("contributionLevel")) {
                            continue;
                        }
                        contributor.setContributionLevel(reader.nextInt());
                    }
                }
                ContributorHandler.contributors.put(contributor.ign, contributor);
                reader.endObject();
            }
            reader.endArray();
            reader.close();
            cFile.delete();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void loadContributorConfig() {
        try {
            final File file = new File(FileHandler.brandon3055Folder, "contributor_settings.json");
            if (!file.exists()) {
                return;
            }
            final JsonReader reader = new JsonReader((Reader)new FileReader(file));
            reader.beginObject();
            while (reader.hasNext()) {
                final String name = reader.nextName();
                reader.beginArray();
                final boolean wings = reader.nextBoolean();
                final boolean badge = reader.nextBoolean();
                final boolean lbadge = reader.nextBoolean();
                if (ContributorHandler.contributors.containsKey(name)) {
                    ContributorHandler.contributors.get(name).contributorWingsEnabled = wings;
                    ContributorHandler.contributors.get(name).patreonBadgeEnabled = badge;
                    ContributorHandler.contributors.get(name).lolnetBadgeEnabled = lbadge;
                }
                reader.endArray();
            }
            reader.endObject();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void saveContributorConfig() {
        try {
            final File file = new File(FileHandler.brandon3055Folder, "contributor_settings.json");
            if (!file.exists()) {
                file.createNewFile();
            }
            final JsonWriter writer = new JsonWriter((Writer)new FileWriter(file));
            writer.beginObject();
            for (final String name : ContributorHandler.contributors.keySet()) {
                writer.name(name);
                writer.beginArray();
                writer.value(ContributorHandler.contributors.get(name).contributorWingsEnabled);
                writer.value(ContributorHandler.contributors.get(name).patreonBadgeEnabled);
                writer.value(ContributorHandler.contributors.get(name).lolnetBadgeEnabled);
                writer.endArray();
            }
            writer.endObject();
            writer.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        ContributorHandler.contributors = new LinkedHashMap<String, Contributor>();
        ContributorHandler.successfulLoad = false;
    }
    
    public static class DLThread extends Thread
    {
        private boolean finished;
        private boolean failed;
        
        public DLThread() {
            super("DE Contributors DL Thread");
            this.finished = false;
            this.failed = false;
        }
        
        @Override
        public void run() {
            super.run();
            try {
                final File cFile = new File(FileHandler.brandon3055Folder, "contributors.json");
                FileHandler.downloadFile("http://www.brandon3055.com/json/DEContributors.json", cFile);
                this.finished = true;
            }
            catch (final Exception e) {
                LogHelper.error((Object)"Failed to download contributors list");
                this.failed = true;
                e.printStackTrace();
            }
        }
        
        public boolean isFinished() {
            return this.finished;
        }
        
        public boolean isFailed() {
            return this.failed;
        }
    }
    
    public static class Contributor
    {
        public String name;
        public String ign;
        public String contribution;
        public String details;
        public String website;
        private int contributionLevel;
        public boolean contributorWingsEnabled;
        public boolean patreonBadgeEnabled;
        private boolean validated;
        private boolean isValid;
        public boolean hasWings;
        public boolean isPatreonSupporter;
        public boolean lolnetBadgeEnabled;
        public boolean isLolnetContributor;
        
        public Contributor() {
            this.contribution = "";
            this.details = "";
            this.contributorWingsEnabled = true;
            this.patreonBadgeEnabled = true;
            this.validated = false;
            this.hasWings = false;
            this.isPatreonSupporter = false;
            this.lolnetBadgeEnabled = true;
            this.isLolnetContributor = false;
        }
        
        public boolean isUserValid(final EntityPlayer player) {
            if (player == null) {
                return false;
            }
            if (!this.validated) {
                this.isValid = !UUID.nameUUIDFromBytes(("OfflinePlayer:" + player.func_70005_c_()).getBytes(Charsets.UTF_8)).equals(player.func_110124_au());
                this.validated = true;
            }
            return this.isValid;
        }
        
        public void setContribution(final String contribution) {
            this.contribution = contribution;
            if (contribution.toLowerCase(Locale.ENGLISH).contains("lolnet")) {
                this.isLolnetContributor = true;
            }
            if (contribution.toLowerCase(Locale.ENGLISH).contains("patreon")) {
                this.isPatreonSupporter = true;
            }
        }
        
        public void setDetails(final String details) {
            this.details = details;
            if (details.toLowerCase(Locale.ENGLISH).contains("lolnet")) {
                this.isLolnetContributor = true;
            }
        }
        
        public void setContributionLevel(final int contributionLevel) {
            this.contributionLevel = contributionLevel;
            if (contributionLevel >= 1) {
                this.hasWings = true;
            }
        }
        
        @Override
        public String toString() {
            return "[Contributor: " + this.name + ", Contribution: " + this.contribution + ", Details: " + this.details + ", Website: " + this.website + "]";
        }
    }
}
