

## Table `Personne` :

| id | nom      | prenom    | numTel     | pseudo     | mdp          |
|----|----------|-----------|------------|------------|--------------|
| 0  | Theodore | Muillerez | 0612345678 | TheoDu63   | JadoreTWS    |
| 1  | Lucas    | Battaglia | 0912345678 | lubattagli | Azerty/2003; |
| 2  | Sasha    | Baldassin | 0112345678 | sabaldassi | Azerty/2005; |
| 3  | Maxence  | Villiod   | 0606060606 | mavilliod  | Azerty/2004; |
| 4  | Léa      | Martin    | 0678901234 | lea_martin | L3aM4rt1n!   |
| 5  | Louis    | Garcia    | 0687654321 | louisg     | Garcia21!    |
| 6  | Camille  | Lefèvre   | 0678901678 | camilou    | Lefevre45!   |
| 7  | Hugo     | Moreau    | 0645123789 | hugom      | Moreau789!   |
| 8  | Manon    | Roux      | 0689456723 | manonr     | Roux123!     |
| 9  | Enzo     | Girard    | 0678123456 | enzog      | Girard456!   |
| 10 | Clara    | Bonnet    | 0678345678 | clarab     | Bonnet678!   |

## Table `Syndicat` :

| id | nom         | referent | numTel | adresseMail                                          |
|----|-------------|----------|--------|------------------------------------------------------|
| 0  | MonSyndic   | 0        | 3630   | 7 Place Vasarely, 63178 Aubiere cedex, FRANCE        |
| 1  | SyndicatXYZ | 2        | 3632   | 15 Avenue des Champs-Élysées, 75008 Paris, FRANCE    |
| 2  | SyndicatLMN | 4        | 3633   | 25 Rue du Faubourg Saint-Honoré, 75008 Paris, FRANCE |
| 3  | SyndicatPQR | 6        | 3634   | 6 Rue de la République, 75001 Paris, FRANCE          |

## Table `Immeuble` :

| id | nom          | adresse                                                                                  | syndicat |
|----|--------------|------------------------------------------------------------------------------------------|----------|
| 0  | MonImmeuble  | ISIMA Campus universitaire des Cézeaux 1 rue de la Chebarde CS 60026 63178 Aubière CEDEX | 0        |
| 1  | Mon2Immeuble | Route de SuperBesse, 63610 SUPER BESSE                                                   | 0        |
| 2  | Les Jardins  | 30 Rue du Faubourg Saint-Antoine, 75012 Paris, FRANCE                                    | 2        |
| 3  | Le Palais    | 10 Avenue Foch, 75116 Paris, FRANCE                                                      | 3        |

## Table `Appartement` :

| id | etage | numero | superficie | immeuble |
|----|-------|--------|------------|----------|
| 0  | 0     | 01     | 25         | 0        |
| 1  | 0     | 02     | 25         | 0        |
| 2  | 0     | 03     | 25         | 0        |
| 3  | 0     | 04     | 25         | 0        |
| 4  | 1     | 11     | 25         | 0        |
| 5  | 1     | 12     | 25         | 0        |
| 6  | 1     | 13     | 25         | 0        |
| 7  | 1     | 14     | 25         | 0        |
| 8  | 0     | 01     | 50         | 1        |
| 9  | 0     | 02     | 50         | 1        |
| 10 | 0     | 03     | 50         | 1        |
| 11 | 0     | 04     | 50         | 1        |
| 12 | 1     | 11     | 50         | 1        |
| 13 | 1     | 12     | 50         | 1        |
| 14 | 1     | 13     | 50         | 1        |
| 15 | 1     | 14     | 50         | 1        |
| 16 | 2     | 21     | 100        | 1        |
| 17 | 2     | 22     | 100        | 1        |
| 18 | 0     | 01     | 20         | 2        |
| 19 | 0     | 02     | 20         | 2        |
| 20 | 1     | 11     | 20         | 2        |
| 21 | 1     | 12     | 20         | 2        |
| 22 | 2     | 21     | 20         | 2        |
| 23 | 2     | 22     | 20         | 2        |
| 24 | 3     | 31     | 20         | 2        |
| 25 | 3     | 32     | 20         | 2        |
| 26 | 0     | 01     | 30         | 3        |
| 27 | 0     | 02     | 30         | 3        |
| 28 | 0     | 03     | 30         | 3        |
| 29 | 0     | 04     | 30         | 3        |

## Table `Occupation` :

| personne | status | appartement |
|----------|--------|-------------|
| 0        | 0      | 0           |
| 2        | 0      | 2           |
| 10       | 0      | 3           |
| 4        | 0      | 4           |
| 6        | 0      | 6           |
| 7        | 0      | 7           |
| 2        | 0      | 7           | 
| 8        | 0      | 8           |
| 9        | 0      | 9           |
| 4        | 0      | 10          |
| 1        | 0      | 14          |
| 7        | 0      | 15          |
| 8        | 0      | 16          |
| 4        | 0      | 17          |
| 9        | 0      | 18          |
| 5        | 0      | 19          |
| 6        | 0      | 20          |
| 4        | 0      | 21          |
| 4        | 0      | 22          |
| 1        | 0      | 23          |
| 8        | 0      | 24          |
| 0        | 0      | 26          |
| 10       | 0      | 28          |
| 10       | 0      | 29          |
| 9        | 1      | 1           |
| 3        | 1      | 2           |
| 1        | 1      | 3           |
| 9        | 1      | 6           |
| 10       | 1      | 7           |
| 0        | 1      | 8           |
| 1        | 1      | 9           |
| 0        | 1      | 10          |
| 6        | 1      | 11          |
| 6        | 1      | 12          |
| 2        | 1      | 13          |
| 6        | 1      | 15          |
| 5        | 1      | 16          |
| 8        | 1      | 18          |
| 8        | 1      | 19          |
| 1        | 1      | 20          |
| 3        | 1      | 21          |
| 2        | 1      | 22          |
| 6        | 1      | 23          |
| 8        | 1      | 25          |
| 0        | 1      | 26          |
| 4        | 1      | 27          |
| 3        | 1      | 29          |