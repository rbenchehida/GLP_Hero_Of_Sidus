package engine.process.factory;

import engine.data.quest.Quest;
import engine.data.spell.FireSpell;
import engine.data.spell.HealSpell;
import engine.data.spell.ShieldSpell;
import engine.map.Block;
import engine.mobile.npc.*;

import java.util.ArrayList;

public class NPCFactory {
    public static NPC createNurse(Block position) {
        ArrayList<String> dialogues = new ArrayList<>();
        dialogues.add("Oh, tu as l'air épuisé. Laisse-moi te soigner. À partir du niveau 10, je pourrai aussi restaurer ton mana.");
        dialogues.add("Bon courage à toi Héros !");

        return new Nurse(position, "Sarah", dialogues);
    }

    public static NPC createNinjaYellow(Block position) {
        ArrayList<String> dialogues = new ArrayList<>();
        dialogues.add("Héros... enfin te voilà.");
        dialogues.add("Les vents du Désert d'Hélios murmuraient ton retour depuis des lunes.");
        dialogues.add("Je suis le Ninja Jaune, gardien de ces dunes sacrées.");
        dialogues.add("Durant ton sommeil de dix ans, le désert a été corrompu par les ombres de Garmadon.");
        dialogues.add("Au cœur des dunes repose un temple ancien contenant un fragment de ta mémoire.");
        dialogues.add("Traverse le désert et retrouve la force qui sommeille en toi.");
        dialogues.add("Lorsque tu auras parlé à mon ami Casper, un esprit bleu bienveillant, rends-toi ensuite auprès de Laval le lion.");
        dialogues.add("Tu le trouveras à droite du village, entre les deux tours. Il garde l'entrée sacrée.");

        return new NPC(position, "NinjaYellow", dialogues);
    }
    public static NPC createKnight(Block position){
        Quest garmadonQuest = new Quest(
                "D_BOSS_01",
                "Garmadon",
                "Éliminez la terreur des ténèbres : Garmadon.",
                "KILL",
                "Garamadon",
                1,
                4000, 20000, null, null
        );
        garmadonQuest.setPrerequisiteQuestId("D_TUTO_03");

        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Chevalier Doré : Je suis celui qu'on appelait l'Espoir d'Helios.");
        introDialogues.add("J'ai affronté Garmadon en combat singulier. J'ai failli l'emporter... mais il m'a brisé.");
        introDialogues.add("Mes troupes gisent sous la terre. Mon épée est en miettes.");
        introDialogues.add("Toi, tu as l'épée Sidera. L'arme légendaire. C'est un signe.");
        introDialogues.add("Garmadon attend tout en bas. Descends. Terrassé-le.");
        introDialogues.add("Fais ce que je n'ai pas réussi à faire. Deviens le héros que je n'ai pas été.");

        return new QuestGiver(
                position,
                "Knight",
                introDialogues,
                "Chevalier Doré : Combats avec l'âme d'un lion. Garmadon ne doit pas survivre.",
                 "Garmadon s'effondre. Les ténèbres reculent. Tu as fait ce que le Chevalier Doré n'a pas réussi.",
                "Chevalier Doré : Tu as terrassé Garmadon. Je peux enfin reposer en paix. Merci, héros. Merci...",
                garmadonQuest
        );

    }
    public static NPC createMonk(Block position) {
        Quest desertQuest = new Quest(
                "D_TUTO_03",
                "Défendre temple d'Hélios",
                "Tuer les Skullos ",
                "KILL",
                "Skullos",
                7,
                425, 7000, new HealSpell(), null
        );

        // Création des dialogues d'introduction
        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Monk : Héros... enfin te voilà.");
        introDialogues.add("Les Skullos attaquent le temple d'Helios. Ce sont des morts-vivants ramenés par Garmadon.");
        introDialogues.add("Le temple est le dernier rempart sacré de ce désert. S'il tombe, Helios n'est plus qu'une tombe.");
        introDialogues.add("Je suis vieux, mes jambes ne me portent plus. Toi, tu es notre dernier espoir.");
        introDialogues.add("Va. Tue les Skullos. Purifie ce temple.");
        introDialogues.add("Reviens-moi vivant... Alors seulement, je t'enseignerai la Lueur d'Helios, l'art sacré de la guérison.");

        QuestGiver monk = new QuestGiver(
                position,
                "Monk",
                introDialogues,
                "Défendre le temple d'Helios",
                "Tu as tenu promesse. Les Skullos ne sont plus. J'ai ajouté la Lueur d'Helios dans ton grimoire. Va terrasser Garmadon !",

                "Que la lumière du temple te protège. Bats-toi tel un lion féroce contre Garmadon.",
                desertQuest
        );
        desertQuest.setPrerequisiteQuestId("D_TUTO_02");


        return monk;
    }
    public static NPC createLaval(Block position) {
        Quest lavalQuest = new Quest(
                "D_TUTO_02",
                "Défendre le village d'Hélios",
                "Tuer les garvons",
                "KILL",
                "Garvon",
                5,
                350, 4500, new ShieldSpell(), null
        );

        // Création des dialogues d'introduction
        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Héros... enfin te voilà.");
        introDialogues.add("Mes griffes tremblent. L'ombre de Garmadon s'étend jusqu'ici.");
        introDialogues.add("Les dragons corrompus ne sont plus la seule menace.");
        introDialogues.add("Un village résiste encore. Helios. Ici vivent les derniers enfants du soleil.");
        introDialogues.add("Mais une horde de spectres ailés marche sur ses murailles.");
        introDialogues.add("Autrefois j'étais un grand guerrier, je suis trop vieux désormais pour courir. Toi, tu es notre dernier espoir.");
        introDialogues.add("Sors d'Helios rend toi au temple à droite. Protège ses habitants. Tue les garvons.");
        introDialogues.add("Lorsque tu auras fini de battre les Garvons, rends-toi au temple tout à droite.");
        introDialogues.add("Cherche le moine qui garde le temple. Il pourra t'enseigner l'art de la guérison.");
        introDialogues.add("Reviens-moi vivant... Alors seulement, tu seras digne d'apprendre la technique ultime : le Bouclier du Lion.");

        QuestGiver laval = new QuestGiver(
                position,
                "Laval",
                introDialogues,
                "Défend Helios contre les garvons",
                "Tu as tenu promesse. Le Bouclier du Lion t'attend dans ton grimoire. Va terrasser Garmadon !",
                "Bats-toi de toute tes forces, tel un lion féroce contre Garmadon.Rends-toi au temple. Il se trouve tout à droite.",
                lavalQuest
        );
        lavalQuest.setPrerequisiteQuestId("D_TUTO_01");

        return laval;
    }


    public static NPC createCasper(Block position) {
        Quest grimoireQuest = new Quest(
                "D_TUTO_01",
                "Le Grimoire Ancien",
                "Trouver le grimoire de magie",
                "GATHER",
                "Grimoire",
                1,
                250, 3000, new FireSpell(), null
        );

        // Création des dialogues d'introduction
        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Héros... approche. Je suis Casper, esprit gardien de ces ruines.");
        introDialogues.add("Garmadon m'a terrassé il y a dix ans. Mon corps a péri, mais mon esprit est resté.");
        introDialogues.add("Je suis revenu pour une seule raison : t'enseigner la magie.");
        introDialogues.add("Sans elle, tu ne pourras jamais vaincre le Roi Démon.");
        introDialogues.add("Mais j'ai perdu mon grimoire... Il se trouve dans mon ancienne maison, là-bas à côté du Ninja Jaune.");
        introDialogues.add("Va le chercher. Ramène-le-moi.");
        introDialogues.add("Une fois le grimoire en ma possession, je pourrai éveiller ton potentiel magique et t'enseigner la magie du Feu.");
        introDialogues.add("Va, héros. Ne reviens pas sans lui.");

        QuestGiver casper = new QuestGiver(
                position,
                "Casper",
                introDialogues,
                "Va trouver mon grimoire dans mon ancienne maison. Il est dans un coffre. Une faible lueur magique le tient intact.",
                "Ouvre ton esprit. Je vais t'enseigner la magie du Feu ! (TOUCHE : R pour activer votre sort de feu)",
                "MERCI ! Tu l'as ramené... Après dix ans, mon héritage est de retour. (TOUCHE : R pour activer votre sort de feu)",
                grimoireQuest
        );
        grimoireQuest.setPrerequisiteQuestId("Q_BOSS_01");



        return casper;
    }

    public static NPC createMerchant(Block position) {
        ArrayList<String> dialogues = new ArrayList<>();
        dialogues.add("Bonjour Héros ! J'ai des armes et des potions si tu en as besoin.");
        dialogues.add("N'hésite pas à jeter un œil à ma boutique.");

        Merchant merchant = new Merchant(position, "Colt", dialogues);

        merchant.addItemToStock(ItemFactory.createArmor("Vêtements de voyage"));
        merchant.addItemToStock(ItemFactory.createArmor("Armure en Cuir"));
        merchant.addItemToStock(ItemFactory.createArmor("Armure d'Or"));
        merchant.addItemToStock(ItemFactory.createHealthPotion("SMALL"));
        merchant.addItemToStock(ItemFactory.createHealthPotion("MEDIUM"));
        merchant.addItemToStock(ItemFactory.createHealthPotion("LARGE"));
        merchant.addItemToStock(ItemFactory.createManaPotion("SMALL"));
        merchant.addItemToStock(ItemFactory.createManaPotion("MEDIUM"));
        merchant.addItemToStock(ItemFactory.createManaPotion("LARGE"));

        return merchant;
    }

    public static NPC createVillageChief(Block position) {

        Quest tutoQuest = new Quest(
                "Q_TUTO_01",
                "L'Étoile d'Algol",
                "Récupérez l'Épée Rouillée dans le coffre de la maison du chef.",
                "GATHER",
                "Épée Rouillée",
                1,
                50, 100, null, null
        );

        // Création des dialogues d'introduction
        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Ah, te voilà enfin éveillé...");
        introDialogues.add("Regarde le ciel... Sais-tu ce qui brille d'une lueur si sinistre ? C'est l'Étoile d'Algol.");
        introDialogues.add("Une vieille légende raconte qu'elle annonce le réveil des monstres et le retour des ombres sur nos terres.");
        introDialogues.add("Le monde devient dangereux. Tu vas devoir te battre, mais tu n'as même pas d'arme !");
        introDialogues.add("Va dans ma maison juste derrière moi, j'y ai laissé un vieux coffre.");
        introDialogues.add("Prends l'Épée Rouillée qui s'y trouve. Reviens me voir quand tu l'auras !");
        introDialogues.add("Afin de pouvoir vous mouvoir, très cher héros, vous ferez A pour aller en haut, S pour aller en bas,");
        introDialogues.add("Q pour aller à gauche, D pour aller à droite et enfin F pour attaquer.");

        QuestGiver chief = new QuestGiver(
                position,
                "Bilal",
                introDialogues,
                "Va vite chercher l'Épée Rouillée dans ma maison, tu n'as pas de temps à perdre !",
                "Parfait ! Te voilà armé. L'Étoile d'Algol n'a qu'à bien se tenir. Tu peux maintenant quitter le village, bonne chance !",
                "Tu as déjà l'épée, pars à l'aventure maintenant !",
                tutoQuest
        );

        return chief;
    }

    // =====================================
    // LORE : L'INFORMATEUR (Pas de quête)
    // =====================================
    public static NPC createForestInformant(Block position) {
        ArrayList<String> dialogues = new ArrayList<>();
        dialogues.add("Salutations, voyageur. Tu te trouves dans les Bois de Wishwood.");
        dialogues.add("Depuis l'apparition de l'Étoile d'Algol, l'air s'est alourdi et les créatures de la forêt sont devenues très agressives.");
        dialogues.add("Fais attention où tu mets les pieds. Mon ami le chasseur, juste à côté, cherche des mercenaires pour nettoyer la zone.");

        return new NPC(position, "Leo", dialogues) {};
    }

    // =====================================
    // MISSION 2 : LE CHASSEUR (Slimes + Gobelins)
    // =====================================
    public static NPC createMonsterHunter(Block position) {
        Quest forestQuest = new Quest(
                "Q_FOREST_01",
                "Nettoyage de la Zone",
                "Éliminez 5 Slimes et 3 Gobelins.",
                "KILL",
                "Slime",
                5,
                200, 300, null, null
        );
        // CIBLE 2 ET PRÉREQUIS
        forestQuest.setSecondaryTarget("Bete", 3);
        forestQuest.setPrerequisiteQuestId("Q_TUTO_01");

        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Hé, toi ! Tu m'as l'air de savoir te battre.");
        introDialogues.add("Si tu veux te rendre utile, va chasser 5 Slimes et 3 Bêtes. Ça nous fera des vacances.");

        return new QuestGiver(
                position,
                "Jake",
                introDialogues,
                "Qu'est-ce que tu fais encore là ? Reviens me voir quand tu auras tué les 3 Slimes et les 3 Bêtes !",
                "Beau travail ! Prends ça pour ta peine. D'ailleurs, l'éclaireur un peu plus loin a besoin d'aide pour un plus gros gibier...",
                "Tu as fait du bon boulot. Vas voir l'éclaireur au village il se trouve dans la premiere maison à droite !",
                forestQuest
        );
    }

    public static NPC createInkeeper(Block position) {
        ArrayList<String> dialogues = new ArrayList<>();
        dialogues.add("Bienvenue à l'auberge ! Ça fera 50 pièces d'or pour la nuit.");
        return new Inkeeper(position, "Jean", dialogues, 50);
    }

    public static NPC createOldMan(Block position){
        Quest giantSlimeQuest = new Quest(
                "Q_BOSS_01",
                "Slime Géant",
                "Éliminez le Slime Géant qui règne sur Wishwood.",
                "KILL",
                "Slime Geant",
                1,
                1000, 2500, null, ItemFactory.createWeapon("Sidéra")
        );

        giantSlimeQuest.setPrerequisiteQuestId("Q_FOREST_01");
        ArrayList<String> introDialogues = new ArrayList<>();
        introDialogues.add("Tu es enfin parvenu à notre village.");
        introDialogues.add("Si tu es ici, c'est que Jake t'as envoyé, tu as donc toute ma confiance.");
        introDialogues.add("Aide nous à retrouver la paix dans ce village en éliminant ce gigantesque slime s'il te plaît.");
        introDialogues.add("Ce slime a dévoré l'épée légendaire Sidera. Tue-le, et cette épée sera à toi.");
        introDialogues.add("Si tu as besoin d'acheter des provisions, rends-toi à la maison tout au fond à droite.");
        introDialogues.add("Tu y trouveras un marchand qui te vendra des objets utiles pour ton voyage.");
        introDialogues.add("Lorsque tu auras combattu ce monstre, marche tout à droite afin de rencontrer mon ami d'Helios.");

        return new QuestGiver(
                position,
                "Bob",
                introDialogues,
                "S'il te plaît, élimine-le pour nous, tu seras récompensé.",
                "Beau travail ! Merci d'avoir éliminé ce monstre de Garmadon. L'épée Sidera est dans ton inventaire, équipe-la quand tu veux.",
                "Pour te remercier, j'ai prévenu un ami à moi qui habite à Hélios, il t'accueillera comme il se doit.",
                giantSlimeQuest
        );
    }
}
