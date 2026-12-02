
package com.aisyah.bkk.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aisyah.bkk.R
import com.aisyah.bkk.data.Berita
import com.aisyah.bkk.data.Lowongan
import com.aisyah.bkk.data.Perusahaan
import com.aisyah.bkk.util.loadImage
import com.aisyah.bkk.util.setTextOrHide
import com.aisyah.bkk.util.tanggalIndo

class LowonganAdapter(private val onClick: (Lowongan) -> Unit) :
    ListAdapter<Lowongan, LowonganAdapter.VH>(Diff) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivLogo: ImageView = view.findViewById(R.id.ivLogo)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvCompany: TextView = view.findViewById(R.id.tvCompany)
        val tvMeta: TextView = view.findViewById(R.id.tvMeta)
        val tvSalary: TextView = view.findViewById(R.id.tvSalary)
        val tvDeadline: TextView = view.findViewById(R.id.tvDeadline)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lowongan, parent, false)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val lowongan = getItem(position)

        with(holder) {
            ivLogo.loadImage(lowongan.company?.logoUrl)
            tvTitle.text = lowongan.title
            tvCompany.setTextOrHide(lowongan.company?.name)

            tvMeta.setTextOrHide(
                listOfNotNull(
                    lowongan.type,
                    lowongan.location,
                    lowongan.field
                )
                    .filter { it.isNotBlank() }
                    .joinToString(" • ")
            )

            tvSalary.setTextOrHide(lowongan.salaryText)

            val batas = lowongan.deadline.tanggalIndo()

            tvDeadline.setTextOrHide(
                when {
                    lowongan.isOpen == false -> "Lowongan ditutup"
                    batas != null -> "Batas lamaran: $batas"
                    else -> null
                }
            )

            itemView.setOnClickListener {
                onClick(lowongan)
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<Lowongan>() {
        override fun areItemsTheSame(a: Lowongan, b: Lowongan) =
            a.id == b.id

        override fun areContentsTheSame(a: Lowongan, b: Lowongan) =
            a == b
    }
}

class BeritaAdapter(private val onClick: (Berita) -> Unit) :
    ListAdapter<Berita, BeritaAdapter.VH>(Diff) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivThumb: ImageView = view.findViewById(R.id.ivThumb)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvSummary: TextView = view.findViewById(R.id.tvSummary)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_berita, parent, false)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val berita = getItem(position)

        with(holder) {
            ivThumb.visibility =
                if (berita.thumbUrl.isNullOrBlank()) View.GONE
                else View.VISIBLE

            if (!berita.thumbUrl.isNullOrBlank()) {
                ivThumb.loadImage(berita.thumbUrl)
            }

            tvTitle.text = berita.title
            tvDate.setTextOrHide(berita.publishedAt.tanggalIndo())
            tvSummary.setTextOrHide(berita.summary)

            itemView.setOnClickListener {
                onClick(berita)
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<Berita>() {
        override fun areItemsTheSame(a: Berita, b: Berita) =
            a.id == b.id

        override fun areContentsTheSame(a: Berita, b: Berita) =
            a == b
    }
}

class PerusahaanAdapter(private val onClick: (Perusahaan) -> Unit) :
    ListAdapter<Perusahaan, PerusahaanAdapter.VH>(Diff) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivLogo: ImageView = view.findViewById(R.id.ivLogo)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvCity: TextView = view.findViewById(R.id.tvCity)
        val tvJobs: TextView = view.findViewById(R.id.tvJobs)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_perusahaan, parent, false)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val perusahaan = getItem(position)

        with(holder) {
            ivLogo.loadImage(perusahaan.logoUrl)
            tvName.text = perusahaan.name
            tvCity.setTextOrHide(perusahaan.city)

            tvJobs.setTextOrHide(
                if (perusahaan.openJobsCount > 0)
                    "${perusahaan.openJobsCount} lowongan dibuka"
                else null
            )

            itemView.setOnClickListener {
                onClick(perusahaan)
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<Perusahaan>() {
        override fun areItemsTheSame(a: Perusahaan, b: Perusahaan) =
            a.id == b.id

        override fun areContentsTheSame(a: Perusahaan, b: Perusahaan) =
            a == b
    }
}
