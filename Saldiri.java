public class Saldiri{
  private static int artanHasar=0;
  private static int rakipOkcuSayisi;
  private static int saldiranOkcu=0;


  private static Okcu okcu = new Okcu();
  private static Piyade piyade = new Piyade();
  private static Suvari suvari = new Suvari();

////////////////////////////////////////////////////////////////////////////////////////////////////////////
  public static void saldirma(Oyuncu o,Oyuncu rakip){
    okcuSaldiri(o,rakip);
    piyadeSaldiri(o,rakip);
    suvariSaldiri(o,rakip);
    rakipOkcuSayisi=rakip.getOkcular().size();
    okcuSavunma(o,rakip);
    piyadeSaldiriDevam(o,rakip);
    suvariSaldiriDevam(o,rakip);
    okcuCanaSaldiri(o,rakip);
  }

////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void okcuSaldiri(Oyuncu o,Oyuncu rakip){
    boolean check = false;
    if(o.getOkcular().size()>0){
      for(int i=0; i<o.getOkcular().size() ; i++){
        for(int j=0; j<4 ; j++){    //////////////Kule-Kale-ye Saldırı
          if(!rakip.savunmaBinasiCheck(j)){
            if(rakip.getSavunmaBinasi(j).getCan()>artanHasar+okcu.getHasar()){

              rakip.getSavunmaBinasi(j).setCan((okcu.getHasar()+artanHasar));
              saldiranOkcu=i;
              artanHasar=0;
              break;
              //Kule.getCan(o,j);
            }else{
              artanHasar+=okcu.getHasar()-o.getSavunmaBinasi(j).getCan();
              saldiranOkcu=i;

              rakip.kuleYik(j);
              break;
            }

          }
          if(j==5){
            if(rakip.savunmaBinasiCheck(5))
              check=true;
            break;
          }
        }
      }

      if(o.getOkcular().size()>0 && check){
        for(int saldirilanAsker=0;  saldiranOkcu<o.getOkcular().size() && rakip.getOkcular().size()>0 ;saldiranOkcu++){
            if(artanHasar>=rakip.getOkcu(saldirilanAsker).getCan()){
              artanHasar-=rakip.getOkcu(saldirilanAsker).getCan();
              rakip.askerOldur(rakip.getOkcular(),saldirilanAsker);
            }else{
              artanHasar+=okcu.getHasar()-o.getOkcu(saldirilanAsker).getCan();
              o.askerOldur(o.getOkcular(),saldirilanAsker);
              rakip.askerOldur(rakip.getOkcular(),saldirilanAsker);
            }

        }
      }


    }
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void piyadeSaldiri(Oyuncu o,Oyuncu rakip){
    if(o.getPiyadeler().size()>0){
      for(int i=0; i<o.getPiyadeler().size() ; i++){
        for(int j=0; j<4 ; j++){    //////////////Kule-Kale-ye Saldırı
          if(!rakip.savunmaBinasiCheck(j)){
            o.askerOldur(o.getPiyadeler(),i);

            if(rakip.getSavunmaBinasi(j).getCan()>artanHasar+piyade.getHasar()){

              rakip.getSavunmaBinasi(j).setCan((piyade.getHasar()+artanHasar));
              artanHasar=0;
              i=-1;
              break;

              //Kule.getCan(o,j);
            }else{
              artanHasar=0;
            //  artanHasar+=piyade.getHasar()-SavunmaBinasi.getCan(rakip,j);
              rakip.kuleYik(j);
              i=-1;
              break;

            }

          }
          if(j==5)
              break;
        }
      }
    }
  }
  ////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void suvariSaldiri(Oyuncu o,Oyuncu rakip){
    if(o.getSuvariler().size()>0){
      for(int i=0; i<o.getSuvariler().size() ; i++){
        for(int j=0; j<4 ; j++){    //////////////Kule-Kale-ye Saldırı
          if(!rakip.savunmaBinasiCheck(j)){
            o.askerOldur(o.getSuvariler(),i);

            if(rakip.getSavunmaBinasi(j).getCan()>artanHasar+suvari.getHasar()){

              rakip.getSavunmaBinasi(j).setCan((suvari.getHasar()+artanHasar));
              artanHasar=0;
              i=-1;
              break;

              //Kule.getCan(o,j);
            }else{
              artanHasar=0;
              //artanHasar+=suvari.getHasar()-SavunmaBinasi.getCan(rakip,j);
              rakip.kuleYik(j);
              i=-1;
              break;

            }
          }
          if(j==5)
              break;
        }
      }
    }
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void okcuSavunma(Oyuncu o,Oyuncu rakip){

    if(rakipOkcuSayisi>0){
      int totalHasar = rakipOkcuSayisi*okcu.getHasar();


      if(o.getPiyadeler().size()>0 && totalHasar>0){////piyadeye saldırı
        for(int saldirilanAsker=0; o.getPiyadeler().size()>0 && totalHasar>0 ;){
          if (o.getPiyade(saldirilanAsker).getCan()>okcu.getHasar()+artanHasar){
            o.getPiyade(saldirilanAsker).setCan(o.getPiyade(saldirilanAsker).getCan()-(artanHasar+okcu.getHasar()));
            totalHasar-=okcu.getHasar();
            artanHasar=0;
          }else{
            artanHasar+=okcu.getHasar()-o.getPiyade(saldirilanAsker).getCan();
            o.askerOldur(o.getPiyadeler(),saldirilanAsker);
            totalHasar-=okcu.getHasar();
          }
        }
      }

      if(o.getSuvariler().size()>0 && totalHasar>0){
        for(int saldirilanAsker=0; o.getSuvariler().size()>0 && totalHasar>0 ;){
          if (o.getSuvari(saldirilanAsker).getCan()>okcu.getHasar()+artanHasar){
            o.getSuvari(saldirilanAsker).setCan(o.getSuvari(saldirilanAsker).getCan()-(artanHasar+okcu.getHasar()));
            totalHasar-=okcu.getHasar();
            artanHasar=0;
          }else{
            artanHasar+=okcu.getHasar()-o.getSuvari(saldirilanAsker).getCan();
            o.askerOldur(o.getSuvariler(),saldirilanAsker);
            totalHasar-=okcu.getHasar();
          }
        }
      }
      //o.getOkcu(saldirilanAsker).getCan();
    }
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void piyadeSaldiriDevam(Oyuncu o,Oyuncu rakip){
    int totalHasar=o.getPiyadeler().size()*piyade.getHasar();
    if(o.getPiyadeler().size()>0){
      for(int saldirilanAsker=0; o.getPiyadeler().size()>0 && totalHasar>0 ;){
        if (rakip.getPiyadeler().size()>0){
          totalHasar-=rakip.getPiyade(saldirilanAsker).getCan();
          o.askerOldur(o.getPiyadeler(),saldirilanAsker);
          rakip.askerOldur(rakip.getPiyadeler(),saldirilanAsker);
        }else if(rakip.getSuvariler().size()>0){
          o.askerOldur(o.getPiyadeler(),saldirilanAsker);
          rakip.getSuvari(saldirilanAsker).setCan(rakip.getSuvari(saldirilanAsker).getCan()-piyade.getHasar());
          if(rakip.getSuvari(saldirilanAsker).getCan()<=0)
            rakip.askerOldur(rakip.getSuvariler(),saldirilanAsker);
          totalHasar-=piyade.getHasar();
        }else if(rakip.getOkcular().size()>0){
          o.getPiyade(saldirilanAsker).setCan(rakip.getPiyade(saldirilanAsker).getCan()-Okcu.getOkcuYakinSaldiri());
          if(o.getPiyade(saldirilanAsker).getCan()<=0)
            o.askerOldur(o.getPiyadeler(),saldirilanAsker);
          totalHasar-=rakip.getOkcu(saldirilanAsker).getCan();
          rakip.askerOldur(rakip.getOkcular(),saldirilanAsker);
        }else{
          rakip.setCan(rakip.getCan()-totalHasar);
          totalHasar=0;
        }

      }
    }
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void suvariSaldiriDevam(Oyuncu o,Oyuncu rakip){
    int totalHasar=o.getSuvariler().size()*suvari.getHasar();
    if(o.getSuvariler().size()>0){
      for(int saldirilanAsker=0; o.getSuvariler().size()>0 && totalHasar>0 ;){
        if (rakip.getPiyadeler().size()>0){
          totalHasar-=rakip.getPiyade(saldirilanAsker).getCan();
          rakip.askerOldur(rakip.getPiyadeler(),saldirilanAsker);
          o.getSuvari(saldirilanAsker).setCan(o.getSuvari(saldirilanAsker).getCan()-piyade.getHasar());
          if(o.getSuvari(saldirilanAsker).getCan()<=0)
            o.askerOldur(o.getSuvariler(),saldirilanAsker);
        }else if(rakip.getSuvariler().size()>0){
          o.askerOldur(o.getSuvariler(),saldirilanAsker);
          totalHasar-=rakip.getSuvari(saldirilanAsker).getCan();
          rakip.askerOldur(rakip.getSuvariler(),saldirilanAsker);
        }else if(rakip.getOkcular().size()>0){
          o.getSuvari(saldirilanAsker).setCan(o.getSuvari(saldirilanAsker).getCan()-Okcu.getOkcuYakinSaldiri());
          if(o.getSuvari(saldirilanAsker).getCan()<=0)
            o.askerOldur(o.getSuvariler(),saldirilanAsker);
          totalHasar-=rakip.getOkcu(saldirilanAsker).getCan();
          rakip.askerOldur(rakip.getOkcular(),saldirilanAsker);
        }else{
          rakip.setCan(rakip.getCan()-totalHasar);
          totalHasar=0;
        }

      }
    }
  }
////////////////////////////////////////////////////////////////////////////////////////////////////////////
  private static void okcuCanaSaldiri(Oyuncu o,Oyuncu rakip){
    if (o.getSuvariler().size()+o.getPiyadeler().size()>0 && o.getOkcular().size()>saldiranOkcu)
      rakip.setCan(rakip.getCan()-((o.getOkcular().size()-saldiranOkcu)*okcu.getHasar()));
  }
}
