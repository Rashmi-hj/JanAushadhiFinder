package com.example.janaushadhifinder.data.repository

import com.example.janaushadhifinder.data.model.Medicine
import com.example.janaushadhifinder.data.model.MedicineCategory

object MedicineDatabase {

    val medicines = listOf(
        Medicine("JA001","Augmentin 625","Amoxicillin + Clavulanic Acid 625mg","Amoxicillin 500mg + Clavulanic Acid 125mg",MedicineCategory.ANTIBIOTICS,220.0,28.0,"Tablet","625mg","10 tablets","PMBI","JA-AMC-625","Broad-spectrum antibiotic for bacterial infections.", listOf("Nausea","Diarrhea","Allergic reactions"), listOf("Respiratory infections","UTI","Skin infections","Dental infections")),
        Medicine("JA002","Crocin 500","Paracetamol 500mg","Paracetamol IP 500mg",MedicineCategory.ANALGESICS,32.0,6.5,"Tablet","500mg","15 tablets","PMBI","JA-PCM-500","Analgesic and antipyretic for pain and fever.", listOf("Rare liver damage with overdose"), listOf("Fever","Headache","Body pain","Toothache")),
        Medicine("JA003","Glycomet 500 SR","Metformin Hydrochloride SR 500mg","Metformin HCl IP 500mg",MedicineCategory.DIABETES,65.0,9.0,"Tablet","500mg SR","10 tablets","PMBI","JA-MET-500SR","First-line oral antidiabetic for Type 2 Diabetes.", listOf("Nausea","Vomiting","Diarrhea"), listOf("Type 2 Diabetes","PCOS","Pre-diabetes")),
        Medicine("JA004","Amlokind-AT","Amlodipine Besylate 5mg","Amlodipine Besylate IP 5mg",MedicineCategory.CARDIOVASCULAR,78.0,12.0,"Tablet","5mg","10 tablets","PMBI","JA-AML-5","Calcium channel blocker for hypertension and angina.", listOf("Ankle swelling","Flushing","Headache"), listOf("Hypertension","Angina pectoris","Coronary artery disease")),
        Medicine("JA005","Pantocid / Pan D","Pantoprazole 40mg","Pantoprazole Sodium IP 40mg",MedicineCategory.GASTRO,110.0,14.0,"Tablet","40mg","10 tablets","PMBI","JA-PAN-40","Proton pump inhibitor for acid-related disorders.", listOf("Headache","Diarrhea","Nausea"), listOf("GERD","Peptic ulcer","H. pylori eradication")),
        Medicine("JA006","Atorva / Lipitor","Atorvastatin Calcium 10mg","Atorvastatin Calcium 10mg",MedicineCategory.CARDIOVASCULAR,95.0,11.0,"Tablet","10mg","10 tablets","PMBI","JA-ATV-10","Statin for lowering cholesterol.", listOf("Muscle pain","Liver enzyme elevation"), listOf("Hypercholesterolemia","Cardiovascular risk reduction")),
        Medicine("JA007","Alerid / Zyrtec","Cetirizine Hydrochloride 10mg","Cetirizine HCl IP 10mg",MedicineCategory.RESPIRATORY,38.0,5.5,"Tablet","10mg","10 tablets","PMBI","JA-CET-10","Second-generation antihistamine.", listOf("Mild drowsiness","Dry mouth","Headache"), listOf("Allergic rhinitis","Urticaria","Skin allergies")),
        Medicine("JA008","Azithral / Zithromax","Azithromycin 500mg","Azithromycin Dihydrate IP 500mg",MedicineCategory.ANTIBIOTICS,145.0,22.0,"Tablet","500mg","3 tablets","PMBI","JA-AZI-500","Macrolide antibiotic for bacterial infections.", listOf("Nausea","Diarrhea","Abdominal pain"), listOf("Pneumonia","Throat infections","Typhoid")),
        Medicine("JA009","Thyronorm / Eltroxin","Levothyroxine Sodium 50mcg","Levothyroxine Sodium USP 50mcg",MedicineCategory.ENDOCRINE,55.0,8.0,"Tablet","50mcg","120 tablets","PMBI","JA-LVT-50","Thyroid hormone replacement.", listOf("Palpitations if overdose","Insomnia","Weight loss"), listOf("Hypothyroidism","Goiter","Thyroid cancer adjunct")),
        Medicine("JA010","Brufen / Combiflam","Ibuprofen 400mg","Ibuprofen IP 400mg",MedicineCategory.ANALGESICS,45.0,7.0,"Tablet","400mg","10 tablets","PMBI","JA-IBU-400","NSAID for pain, inflammation and fever.", listOf("Gastric irritation","Nausea","Increased BP"), listOf("Pain relief","Arthritis","Fever","Dysmenorrhea")),
        Medicine("JA011","Losar / Cozaar","Losartan Potassium 50mg","Losartan Potassium IP 50mg",MedicineCategory.CARDIOVASCULAR,88.0,13.0,"Tablet","50mg","10 tablets","PMBI","JA-LOS-50","ARB for hypertension.", listOf("Dizziness","Hyperkalemia","Renal impairment"), listOf("Hypertension","Diabetic nephropathy","Heart failure")),
        Medicine("JA012","Ecosprin","Aspirin 75mg","Acetylsalicylic Acid IP 75mg",MedicineCategory.CARDIOVASCULAR,30.0,4.5,"Tablet","75mg","14 tablets","PMBI","JA-ASP-75","Antiplatelet agent for cardiovascular protection.", listOf("GI bleeding","Gastric irritation"), listOf("Post-MI prevention","Stroke prevention","Antiplatelet therapy")),
        Medicine("JA013","Omez / Prilosec","Omeprazole 20mg","Omeprazole IP 20mg",MedicineCategory.GASTRO,72.0,10.0,"Capsule","20mg","10 capsules","PMBI","JA-OME-20","PPI for acid reduction.", listOf("Headache","Diarrhea","Nausea"), listOf("Peptic ulcer","GERD","H. pylori eradication")),
        Medicine("JA014","D-Rise / Calcirol","Cholecalciferol 60000 IU","Cholecalciferol (Vitamin D3) 60000 IU",MedicineCategory.VITAMINS,48.0,8.0,"Capsule","60000 IU","4 capsules","PMBI","JA-VD3-60K","Vitamin D3 supplement.", listOf("Hypercalcemia if overdose","Nausea"), listOf("Vitamin D deficiency","Osteoporosis","Rickets")),
        Medicine("JA015","Montair / Singulair","Montelukast Sodium 10mg","Montelukast Sodium 10mg",MedicineCategory.RESPIRATORY,125.0,18.0,"Tablet","10mg","10 tablets","PMBI","JA-MON-10","Leukotriene receptor antagonist for asthma.", listOf("Headache","Mood changes","Abdominal pain"), listOf("Asthma prophylaxis","Allergic rhinitis")),
        Medicine("JA016","Shelcal 500","Calcium Carbonate 500mg","Calcium Carbonate IP 500mg",MedicineCategory.VITAMINS,180.0,22.0,"Tablet","500mg","15 tablets","PMBI","JA-CAL-500","Calcium supplement for bone health.", listOf("Constipation","Nausea"), listOf("Calcium deficiency","Osteoporosis","Pregnancy")),
        Medicine("JA017","Dolo 650","Paracetamol 650mg","Paracetamol IP 650mg",MedicineCategory.ANALGESICS,36.0,8.0,"Tablet","650mg","15 tablets","PMBI","JA-PCM-650","Higher strength paracetamol.", listOf("Rare liver damage with overdose"), listOf("High fever","Body pain","Post-vaccination fever")),
        Medicine("JA018","Cifran / Ciplox","Ciprofloxacin 500mg","Ciprofloxacin HCl IP 500mg",MedicineCategory.ANTIBIOTICS,130.0,18.0,"Tablet","500mg","10 tablets","PMBI","JA-CIP-500","Broad-spectrum fluoroquinolone antibiotic.", listOf("Nausea","Diarrhea","Tendon damage (rare)"), listOf("UTI","Respiratory infections","Typhoid","Skin infections")),
        Medicine("JA019","Becosules / Polybion","Vitamin B Complex","Thiamine + Riboflavin + Pyridoxine + B12 + Folic Acid",MedicineCategory.VITAMINS,85.0,12.0,"Capsule","Standard","20 capsules","PMBI","JA-VBC-001","Complete Vitamin B complex supplement.", listOf("Urine discoloration (harmless)","Nausea if taken empty stomach"), listOf("B vitamin deficiency","Neuropathy","Fatigue","Mouth ulcers")),
        Medicine("JA020","Voveran / Voltaren","Diclofenac Sodium 50mg","Diclofenac Sodium IP 50mg",MedicineCategory.ANALGESICS,42.0,6.0,"Tablet","50mg","10 tablets","PMBI","JA-DCL-50","NSAID for pain and inflammation.", listOf("Gastric irritation","Nausea","Increased BP"), listOf("Arthritis","Back pain","Muscle pain","Dental pain")),
        Medicine("JA021","Telma / Telmikind","Telmisartan 40mg","Telmisartan IP 40mg",MedicineCategory.CARDIOVASCULAR,95.0,14.0,"Tablet","40mg","10 tablets","PMBI","JA-TEL-40","ARB for hypertension.", listOf("Dizziness","Back pain","Diarrhea"), listOf("Hypertension","Cardiovascular risk reduction","Diabetic nephropathy")),
        Medicine("JA022","Metrogyl / Flagyl","Metronidazole 400mg","Metronidazole IP 400mg",MedicineCategory.GASTRO,28.0,4.0,"Tablet","400mg","15 tablets","PMBI","JA-MTR-400","Antibiotic and antiprotozoal for gut infections.", listOf("Nausea","Metallic taste","Dizziness"), listOf("Amoebiasis","Giardiasis","Dental infections","H. pylori eradication")),
        Medicine("JA023","Allegra / Fexova","Fexofenadine 120mg","Fexofenadine HCl IP 120mg",MedicineCategory.RESPIRATORY,115.0,16.0,"Tablet","120mg","10 tablets","PMBI","JA-FEX-120","Non-drowsy antihistamine for allergies.", listOf("Headache","Nausea","Drowsiness (rare)"), listOf("Allergic rhinitis","Urticaria","Hay fever","Skin allergies")),
        Medicine("JA024","Neurobion / Methylcobalamin","Methylcobalamin 500mcg","Methylcobalamin USP 500mcg",MedicineCategory.NEUROLOGY,95.0,14.0,"Tablet","500mcg","10 tablets","PMBI","JA-MCB-500","Active form of Vitamin B12 for nerve health.", listOf("Nausea (rare)","Skin rash (rare)"), listOf("B12 deficiency","Diabetic neuropathy","Peripheral neuropathy","Anemia")),
        Medicine("JA025","Rosuvas / Crestor","Rosuvastatin Calcium 10mg","Rosuvastatin Calcium 10mg",MedicineCategory.CARDIOVASCULAR,185.0,22.0,"Tablet","10mg","10 tablets","PMBI","JA-ROS-10","Potent statin for lowering LDL cholesterol.", listOf("Muscle pain","Headache","Liver enzyme elevation"), listOf("High cholesterol","Cardiovascular risk reduction","Atherosclerosis")),
        Medicine("JA026","Gabapin / Neurontin","Gabapentin 300mg","Gabapentin IP 300mg",MedicineCategory.NEUROLOGY,165.0,24.0,"Capsule","300mg","10 capsules","PMBI","JA-GAB-300","Anticonvulsant and neuropathic pain agent.", listOf("Drowsiness","Dizziness","Ataxia","Fatigue"), listOf("Neuropathic pain","Epilepsy","Postherpetic neuralgia","Restless legs syndrome")),
        Medicine("JA027","Tryptomer / Elavil","Amitriptyline Hydrochloride 10mg","Amitriptyline HCl IP 10mg",MedicineCategory.PSYCHIATRY,42.0,6.0,"Tablet","10mg","10 tablets","PMBI","JA-AMT-10","Tricyclic antidepressant for depression and nerve pain.", listOf("Drowsiness","Dry mouth","Constipation","Blurred vision"), listOf("Depression","Neuropathic pain","Migraine prevention","Insomnia")),
        Medicine("JA028","Emeset / Zofran","Ondansetron 4mg","Ondansetron HCl IP 4mg",MedicineCategory.GASTRO,75.0,11.0,"Tablet","4mg","10 tablets","PMBI","JA-OND-4","Antiemetic for nausea and vomiting.", listOf("Headache","Constipation","Dizziness"), listOf("Chemotherapy-induced nausea","Post-surgery nausea","Gastroenteritis","Morning sickness")),
        Medicine("JA029","Doxt / Vibramycin","Doxycycline Hyclate 100mg","Doxycycline Hyclate IP 100mg",MedicineCategory.ANTIBIOTICS,95.0,14.0,"Capsule","100mg","10 capsules","PMBI","JA-DOX-100","Broad-spectrum tetracycline antibiotic.", listOf("Photosensitivity","Nausea","Esophageal irritation"), listOf("Acne","Malaria prevention","Respiratory infections","STIs")),
        Medicine("JA030","Lyrica / Pregabid","Pregabalin 75mg","Pregabalin IP 75mg",MedicineCategory.NEUROLOGY,210.0,28.0,"Capsule","75mg","10 capsules","PMBI","JA-PRG-75","Anticonvulsant for neuropathic pain and anxiety.", listOf("Dizziness","Drowsiness","Weight gain","Blurred vision"), listOf("Diabetic neuropathy","Fibromyalgia","Epilepsy","Generalized anxiety disorder"))
    )

    fun searchMedicines(query: String): List<Medicine> {
        if (query.isBlank()) return emptyList()
        val q = query.lowercase().trim()
        return medicines.filter { m ->
            m.brandedName.lowercase().contains(q) ||
                    m.genericName.lowercase().contains(q) ||
                    m.composition.lowercase().contains(q) ||
                    m.category.displayName.lowercase().contains(q) ||
                    m.uses.any { it.lowercase().contains(q) }
        }.sortedByDescending { m ->
            when {
                m.brandedName.lowercase().startsWith(q) -> 3
                m.genericName.lowercase().startsWith(q) -> 2
                else -> 1
            }
        }
    }

    fun getMedicineById(id: String): Medicine? = medicines.find { it.id == id }
}