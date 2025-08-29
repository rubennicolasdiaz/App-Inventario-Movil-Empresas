package com.rubennicolas.inventariomovil.logica

import android.util.Log
import com.rubennicolas.inventariomovil.dominio.Usuario
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest

class ConexionSupabase {

    companion object{

        const val TABLA_USUARIOS = "usuarios"
        const val SUPABASE_URL = "https://jajolxtfokcpttaecgxf.supabase.co"
        const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Impham9seHRmb2tjcHR0YWVjZ3hmIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTYyMjk0NTksImV4cCI6MjA3MTgwNTQ1OX0.favrim87BH8WvLisH-TJ9fysRuSw-n8K44CWzsvT56Y"

        fun getSupabaseClient():SupabaseClient{

            return createSupabaseClient(

                supabaseUrl = SUPABASE_URL,
                supabaseKey = SUPABASE_KEY
            ) {
                install(Postgrest)
            }
        }

        suspend fun loginSupabase(supabaseClient: SupabaseClient): List<Usuario>{

            var listaUsuarios: List<Usuario> = emptyList()
            try{
                listaUsuarios = supabaseClient.postgrest[TABLA_USUARIOS].select().decodeList<Usuario>()
            }catch(e:Exception){
                Log.e("ERROR_SUPABASE",e.message.toString())

            }
            return listaUsuarios
        }
    }
}