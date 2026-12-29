import 'package:flutter/material.dart';

class ProdukDetail extends StatefulWidget {
  final String? kodeProduk;
  final String? namaProduk;
  final int? harga;

  const ProdukDetail({
    super.key,
    this.kodeProduk,
    this.namaProduk,
    this.harga,
  });

  @override
  State<ProdukDetail> createState() => _ProdukDetailState();
}

class _ProdukDetailState extends State<ProdukDetail> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Detail Produk')),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text('Kode Produk : ${widget.kodeProduk ?? '-'}'),
            const SizedBox(height: 8),
            Text('Nama Produk : ${widget.namaProduk ?? '-'}'),
            const SizedBox(height: 8),
            Text('Harga : Rp ${widget.harga ?? 0}'),
          ],
        ),
      ),
    );
  }
}
