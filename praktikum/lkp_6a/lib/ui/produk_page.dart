import 'package:flutter/material.dart';
import '../tema.dart';
import 'produk_detail.dart';
import 'produk_form.dart';

class ProdukPage extends StatefulWidget {
  const ProdukPage({super.key});

  @override
  State createState() => _ProdukPageState();
}

class _ProdukPageState extends State<ProdukPage> {
  final List _daftarProduk = [
    {'kodeProduk': 'A001', 'namaProduk': 'Kulkas', 'harga': 2500000},
    {'kodeProduk': 'A002', 'namaProduk': 'TV', 'harga': 5000000},
    {'kodeProduk': 'A003', 'namaProduk': 'Mesin Cuci', 'harga': 1500000},
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Data Produk'),
        actions: [
          IconButton(
            icon: const Icon(Icons.add),
            onPressed: () async {
              final hasil = await Navigator.push(
                context,
                MaterialPageRoute(builder: (context) => const ProdukForm()),
              );

              if (hasil is Map) {
                setState(() {
                  _daftarProduk.add(hasil);
                });
              }
            },
          ),
        ],
      ),
      body: ListView.builder(
        itemCount: _daftarProduk.length,
        itemBuilder: (context, index) {
          final item = _daftarProduk[index] as Map;
          return ItemProduk(
            kodeProduk: item['kodeProduk'] as String?,
            namaProduk: item['namaProduk'] as String?,
            harga: item['harga'] as int?,
          );
        },
      ),
    );
  }
}

class ItemProduk extends StatelessWidget {
  final String? kodeProduk;
  final String? namaProduk;
  final int? harga;

  const ItemProduk({
    super.key,
    this.kodeProduk,
    this.namaProduk,
    this.harga,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: () {
        Navigator.push(
          context,
          MaterialPageRoute(
            builder: (context) => ProdukDetail(
              kodeProduk: kodeProduk,
              namaProduk: namaProduk,
              harga: harga,
            ),
          ),
        );
      },
      child: Card(
        color: warnaKartu,
        margin: const EdgeInsets.symmetric(horizontal: 12, vertical: 6),
        child: ListTile(
          leading: const CircleAvatar(
            backgroundColor: warnaUtama,
            foregroundColor: Colors.white,
            child: Icon(Icons.shopping_bag),
          ),
          title: Text(namaProduk ?? ''),
          subtitle: Text('Rp ${harga ?? 0}'),
          trailing: const Icon(Icons.chevron_right),
        ),
      ),
    );
  }
}
